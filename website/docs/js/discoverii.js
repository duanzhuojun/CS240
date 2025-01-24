const JSPDF = window.jspdf;
const SAVE_TIMEOUT = 1000;


function exportPDF() {
    var pageWidth = 8.5,
        pageHeight = 11,
        lineHeight = 1.2,
        margin = 1,
        maxLineHeight = pageHeight - margin * 2,
        maxLineWidth = pageWidth - margin * 2,
        titleSize = 10,
        fontSize = 10,
        ptsPerInch = 72,
        font = "helvetica",
        oneLineHeight = (fontSize * lineHeight) / ptsPerInch,
        halfLine = 0.5 * oneLineHeight,
        questionsPerPage = 5,
        boxHeight = maxLineHeight / questionsPerPage - 2 * oneLineHeight;
    
    const doc = new JSPDF.jsPDF({
        unit: "in",
        lineHeight: lineHeight,
        format: "letter",
        orientation: "portrait"
    });

    // TODO Save cover page with student names and assignment

    var questions = document.getElementsByClassName('question');
    for (var i = 0; i < questions.length; i++) {
        var t = questions[i].querySelector(".question-text");
        var q = questions[i].querySelector(".question-box");
        
        var yOffset = margin + (i % questionsPerPage) * maxLineHeight / questionsPerPage;

        doc.setFont(font, "bold").setFontSize(titleSize);
        doc.text(`Q${i + 1}. ${t.innerHTML}`, margin, yOffset);
        
        doc.setLineWidth(.01);
        doc.rect(margin - halfLine, yOffset + halfLine, maxLineWidth + oneLineHeight, boxHeight);

        var text = doc.setFont(font, "normal").setFontSize(fontSize).splitTextToSize(q.value, maxLineWidth);
        doc.text(text, margin, yOffset + 1.5 * oneLineHeight);
        
        if ((i + 1) % questionsPerPage == 0 && i + 1 < questions.length) {
            doc.addPage();
        }
    }

    doc.save(getPageName());
}

function clearAll() {
    if (confirm("Are you sure you want to clear all answers and reset the activity?")) {
        //localStorage.clear();
        var pageId = getPageId();
        for (var key in localStorage) {
            if (key.startsWith(pageId)) {
                localStorage.removeItem(key);
            }
        }        

        var questions = document.getElementsByClassName('question-box');
        for (var q of questions) {
            q.value = "";
        }
        curSection = -1;
        updateSections();
    }
}

var saveValue = function (id, value) {
    localStorage.setItem(getPageId() + id, value);
};

var loadValue = function(id, def) {
    return localStorage.getItem(getPageId() + id) ?? def;
}

var getPageName = function() {
    if (location.href[location.href.length - 1] == "/") {
        return location.href.split("/").slice(-2)[0];
    } else {
        return location.href.split("/").slice(-1)[0];
    }
}

var getPageId = function() {
    return location.href;
}

var autoSave = function (timeoutHandle, id, q) {
    if (timeoutHandle !== null) {
        clearTimeout(timeoutHandle);
    }
    timeoutHandle = setTimeout(function () {
        saveValue(id, q.value);
    }, SAVE_TIMEOUT);
    return timeoutHandle;
};

var autoResize = function (element, minimum, border) {
    element.style.height = 0;
    var height = element.scrollHeight + border * 2;
    element.style.height = Math.max(height, minimum) + "px";
}

var lockSection = function(element) {
    element.querySelector(".section-content").classList.add("section-hide");
    var areas = element.querySelectorAll("textarea");
    for (var area of areas) {
        area.readOnly = true;
    }
}

var unlockSection = function(element) {
    element.querySelector(".section-content").classList.remove("section-hide");
    var areas = element.querySelectorAll("textarea");
    for (var area of areas) {
        area.readOnly = false;
    }
}

var hideOverlay = function(element) {
    element.querySelector(".section-overlay").style.visibility = "hidden";
}

var showOverlay = function(element) {
    element.querySelector(".section-overlay").style.visibility = "visible";
}

var initQuestionHandlers = function (id, q) {
    let timeout = null;
    let minSize = q.offsetHeight;
    let borderWidth = q.offsetHeight - q.clientHeight;
    
    if (q.rows > 1) {
        autoResize(q, minSize, borderWidth); // Size at start
        q.addEventListener("input", function(e) {
            autoResize(q, minSize, borderWidth);
        });
    }
    
    q.addEventListener("keyup", function (e) {
        timeout = autoSave(timeout, id, q);
    });

    q.addEventListener("keydown", function (e) {
        if (q.rows == 1) {
            if (e.keyCode == 13) {
                e.preventDefault();
            }
        }
    });
}

var curSection = -1;
var sections = [];

function onContinueClicked() {
    curSection++;
    if (curSection < sections.length) {
        unlockSection(sections[curSection]);
        hideOverlay(sections[curSection]);

        if (curSection < sections.length - 1) {
            showOverlay(sections[curSection + 1]);
        }
    }
    saveValue("curSection", curSection);
}

function revealAll() {
    for (var s of sections) {
        unlockSection(s);
        hideOverlay(s);
    }

    curSection = sections.length - 1;
    saveValue("curSection", curSection);
}

function hideAll() {
    var pageId = getPageId();
    for (var key in localStorage) {
        if (key.startsWith(pageId)) {
            localStorage.removeItem(key);
        }
    }

    curSection = -1;
    updateSections();
}

function updateSections() {
    for (var i = 0; i < sections.length; i++) {
        if (i <= curSection) {
            unlockSection(sections[i]);
        } else {
            lockSection(sections[i]);
        }

        if (i == curSection + 1) {
            showOverlay(sections[i]);
        } else {
            hideOverlay(sections[i])
        }
    };
}

document$.subscribe(function () { // Can't use window.onload because of instant loading
    console.log("Loaded");
    curSection = parseInt(loadValue("curSection", -1))

    var questions = document.getElementsByClassName('question-box');

    for (var i = 0; i < questions.length; i++) {
        let q = questions[i];
        let id = "Q" + i;
        let loaded = loadValue(id, "");
        if (loaded !== "") {
            q.value = loaded;
        }
        initQuestionHandlers(id, q);
    }

    sections = document.getElementsByClassName("section");
    updateSections();
});
