# CS 240 Setup

## Installing Java and an IDE

==Java 21 is the officially supported version of Java for this course.== If
you haven't already installed it, you can download the JDK from the
[Temurin download
site](https://adoptium.net/temurin/archive/?version=21).

There is no required development environment for this class. The sections below includes instructions for configuring VSCode, Eclipse, or IntelliJ IDEA to support the [course style requirements](style.md).

**Select the IDE you wish to use:**

* [VS Code](#vs-code)
* [Eclipse](#eclipse)
* [IntelliJ IDEA](#intellij-idea)
* [Other](#other)

<div class="card" markdown="1">

## VS Code

### Download and Install

Download and install the latest version of [Visual Studio Code](https://code.visualstudio.com/Download).
(Update the program if you already have it installed.)

Next, follow the instructions below closely to configure VS Code for this course.

### Configuring VS Code

Install the following extensions:

* [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
* [Checkstyle for Java](https://marketplace.visualstudio.com/items?itemName=shengchen.vscode-checkstyle)

Uninstall or disable the following extensions. These are installed by
default with the Java Extension Pack, but we won't need them.

* [Intellicode](https://marketplace.visualstudio.com/items?itemName=VisualStudioExptTeam.vscodeintellicode)
* [Maven for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-maven)
* [Project Manager for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-dependency)

### Setup Folder

Download and extract [**cs240_sp25.zip**](cs240_sp25.zip). It should contain:

* `.vscode` - settings and configuration files for CS 159
* `bin` - binary files, which will be created automatically
* `lib` - required libraries, such as JUnit
* `src` - source files, where all your programs will go

Make sure the resulting folder is stored in a sensible location on your computer: don't just leave it in your Downloads folder.

**Now open the `cs240_sp25` folder in VS Code.** It should look like the image below:

![](setup/vscode_open_folder.png)

!!! warning "Common Mistake"
    Make sure you open the `cs240_sp25` folder, not the `src` folder, or an enclosing folder.

    ![](setup/vscode_incorrect.png)

Open `src/demo/HelloWorld.java`, and press F5 to run the program (or click the little run triangle). VS Code will open a Terminal window. The terminal shows: (1) the command used to run the program, and (2) the program's output.

!!! info "Packages"
    The `demo` subfolder matches the package declaration in the `HelloWorld.java` file (`package demo;`). This is how Java organizes code into packages. You will need to make sure your subfolders match your package declarations.
    
    ![](setup/vscode_package.png)

    For instance, if you have a file with `package labs.dance;`, you should create a `labs` folder inside `src`, and a `dance` folder inside `labs`.

### Enable Tests

In the sidebar, open the "Testing" pane (the icon looks like a beaker). Click on "Enable Java Tests", then select "JUnit Jupiter" in the command palette at the top.

![](setup/vscode_tests.png)

You can now run tests from the Testing pane or in a file by clicking on the "Run Test" button next to a test method.

![](setup/vscode_run_tests.png)

Run the tests in `src/demo/HelloWorldTest.java` to verify that everything is working.

</div>

<div class="card" markdown="1">

## Eclipse

### Download and Install

Download and install the latest version of [Eclipse](https://www.eclipse.org/downloads/packages/) if you don't already have it. (Use the Eclipse installer and install the Eclipse IDE for Java Developers.)

### Create a Workspace

When you first open Eclipse, it will ask you to select a workspace. This is the folder where Eclipse will store all of your projects. You should create a new folder for this course.

![](setup/eclipse_workspace.png)

If you want to change the workspace later, you can do so by selecting "File->Switch Workspace".

### Install Checkstyle Plugin

The Eclipse Checkstyle plugin can be installed by following the instructions on this page:

<https://checkstyle.org/eclipse-cs/#!/install>

Once the plugin is installed, the **Google style configuration** can be selected by accessing "Window->Preferences->Checkstyle" and selecting "Google Checks".

### Configure Formatter

The Eclipse auto formatter can be configured to follow the Google guidelines by downloading the the following file:

* [eclipse-java-google-style.xml](https://raw.githubusercontent.com/google/styleguide/gh-pages/eclipse-java-google-style.xml) (right-click and save as)

Then, in Eclipse, go to "Window->Preferences->Java->Code Style->Formatter" and click "Import" to import the XML file.

![](setup/eclipse_formatter.png)

### Setup Example Project

You will need to **create a new Java project** in Eclipse for each lab or assignment.

Let's create a simple project to get started:

1. Select "File->New->Java Project".
2. Name the project something like "demo".
3. Make sure "Create separate folders for sources and class files" is checked.
4. Make sure "Create module-info.java file" is **unchecked**.
5. Click "Finish".

![](setup/eclipse_new_project.png){: width="50%"}

Your code will go in the `src` folder of your project. 

Download [HelloWorld.java](setup/demo/HelloWorld.java) and [HelloWorldTest.java](setup/demo/HelloWorldTest.java) and put them in the `src/demo` folder of your project.

!!! info "Packages"
    The `demo` subfolder matches the package declaration in the `HelloWorld.java` file (`package demo;`). This is how Java organizes code into packages. You will need to make sure your subfolders match your package declarations.

    ![](setup/eclipse_package.png)

    For instance, if you have a file with `package labs.dance;`, you should create a `labs` folder inside `src`, and a `dance` folder inside `labs`.

### Setup JUnit

Open the `HelloWorldTest.java` file. You should see a red underline under `import static org.junit...`. Click on the red lightbulb and select "Fix project setup". Follow the prompts to add the JUnit library to your project.

![](setup/eclipse_test_setup.png)

Now you can run the tests in `HelloWorldTest.java` by right-clicking on the file and selecting "Run As->JUnit Test". Or open the file and use the drop-down next to the run button in the toolbar.

![](setup/eclipse_run_tests.png)

Run the tests in `HelloWorldTest.java` to verify that everything is working.

</div>

<div class="card" markdown="1">

## IntelliJ IDEA

### Download and Install

Download and install the latest version of [Intellij IDEA](https://www.jetbrains.com/idea/download/#community-edition) if you don't already have it.

### Setup Example Project

You will need to **create a new Java project** in IDEA for each lab or assignment.

Let's create a simple project to get started:

1. Select "File->New->Project".
1. Choose "Java" from the list on the left.
1. Name the project something like "demo".
1. Make sure "Add sample code" is **unchecked**.
1. Click "Create".

![](setup/idea_new_project.png)

Your code will go in the `src` folder of your project.

Download [HelloWorld.java](setup/demo/HelloWorld.java) and [HelloWorldTest.java](setup/demo/HelloWorldTest.java) and put them in the `src/demo` folder of your project.

!!! info "Packages"
    The `demo` subfolder matches the package declaration in the `HelloWorld.java` file (`package demo;`). This is how Java organizes code into packages. You will need to make sure your subfolders match your package declarations.

    ![](setup/idea_package.png)

    For instance, if you have a file with `package labs.dance;`, you should create a `labs` folder inside `src`, and a `dance` folder inside `labs`.

### Install Checkstyle Plugin

You will need to install the Checkstyle plugin for IDEA. Follow these steps:

1. Open Settings.
1. Find the Plugins panel.
1. Search for and install Checkstyle-IDEA (search in the Marketplace).

If prompted, restart IDEA. Once installed, you will find the Checkstyle panel in the sidebar.

1. Once installed, find the Checkstyle panel in the sidebar.
1. Select "Google Checks".

![](setup/idea_checkstyle.png)

### Setup Formatter

The IDEA formatting preferences can be configured to follow the Google guidelines by downloading the following file:

* [intellij-java-google-style.xml](https://raw.githubusercontent.com/google/styleguide/gh-pages/intellij-java-google-style.xml) (right-click and save as)

Then, in IDEA, go to "File->Settings->Editor->Code Style->Java" and import the XML file by clicking the gear icon and selecting "Import Scheme":

![](setup/idea_formatter.png)

### Setup JUnit

Open the `HelloWorldTest.java` file. You should see an error on `import static org.junit...`. Select the line and click on the red lightbulb. Choose "Add JUnit5 to classpath" or similar.

![](setup/idea_test_setup.png)

Follow the prompts to add the JUnit library to your project. You can now run tests from the "Structure" panel or by clicking the run button next to a test method.

![](setup/idea_run_tests.png)

Run the tests in `HelloWorldTest.java` to verify that everything is working.

</div>

<div class="card" markdown="1">

## Other

If you have a different IDE that you prefer to use, go for it!

You're on your own for this one, but you can always find resources online.

I recommend configuring it to follow the Google style guide (or follow it yourself). You can find the style guide [here](style.md).

</div>