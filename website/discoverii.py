import glob

def define_env(env):
    """
    This is the hook for defining variables, macros and filters

    - variables: the dictionary that contains the environment variables
    - macro: a decorator function, to declare a macro.
    - filter: a function with one of more arguments,
        used to perform a transformation
    """

    @env.macro
    def ds_menu(include_export=True):
        output = """<div class="ds-menu"><div class="flex-left">"""
        if include_export:
            output += """<button class="md-button md-button--primary" type="button" onclick="javascript:alert$.next('Exporting...');exportPDF()">
    Export as PDF
</button>
"""
        output += """<button class="md-button" type="button" onclick="clearAll()">
        Reset Activity
    </button>
</div>
<div class="flex-stacked">
    <button class="md-button small-button" type="button" onclick="hideAll()">
        Hide All
    </button>
    <button class="md-button small-button" type="button" onclick="revealAll()">
        Show All
    </button>
</div>
"""
        output += """</div>"""
        return output

    @env.macro
    def section_start():
        return """<!-- SECTION_START -->
"""

    @env.macro
    def section_end():
        return """<!-- SECTION_END -->
"""

    @env.macro
    def question(text="", rows=4, inline=False, default="", code=False):
        tag = "span" if inline else "div"
        return f"""<div class="question">
        <{tag} class="question-text" markdown="1">{text}</{tag}>
    <textarea class="question-box{' code' if code else ''}" rows="{rows}">{default}</textarea>
</div>
"""

    @env.macro
    def image(path, width=None, height=None, align="left"):
        if path and path[0] != '/' and not path.startswith("http"):
            path = "../" + path

        style = ""
        if width:
            style += f"width:{width};"
        if height:
            style += f"height:{height};"
        if style:
            style = f' style="{style}"'

        tag = f'<img alt src="{path}"{style}>'
        if align == "center":
            tag = f"<center>{tag}</center>"
        return tag


def on_post_build(env):
    """
    Defer rendering of divs until after markdown processing -- otherwise interferes with formatting
    """
    
    print("Processing Discoverii sections...")
    
    site_dir = env.conf['site_dir']

    # Recursively open all HTML files in the site directory
    for filename in glob.iglob(site_dir + '/act/**/*.html', recursive=True):
        try:
            html = ""
            with open(filename) as f:
                html = f.read()
            
            orig_len = len(html)
            html = html.replace("<!-- SECTION_START -->",
                                                """<div class="section">
    <div class="section-overlay" style="visibility: hidden">
        <button class="section-unlock md-button md-button--primary" type="button" onclick="onContinueClicked()">
            Continue
        </button>
    </div>
    <div class="section-content section-hide">
""")

            html = html.replace("<!-- SECTION_END -->",
                                                """    </div>
        </div>
""")
            
            if html and len(html) != orig_len:
                with open(filename, "w") as f:
                    f.write(html)
                print("Wrote file: " + filename)

        except Exception as e:
            print("Error processing file: " + filename)
            print(e)
            continue


    
