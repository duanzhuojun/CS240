let lastModified = null;
let currentLocation = null;
let interval = null;

async function getLastModified(url) {
    let resp = await fetch(url, {
        method: "HEAD"
    });

    return resp.headers.get('last-modified');
}

async function checkPageUpdate() {
    if (window.location.href !== currentLocation) {
        currentLocation = window.location.href;
        console.log("Now monitoring: " + currentLocation);

        lastModified = Date.parse(await getLastModified(window.location.href)); // Must use fetch if URL changes
        console.log("Page last modified: " + new Date(lastModified).toLocaleString());

        return;
    }

    let modified = await getLastModified(window.location.href);
    if (!modified) {
        console.log("No last-modified header found");

        if (interval) {
            clearInterval(interval);
            console.log("Auto-refresh disabled");
        }

        return;
    }

    // Check if page has been updated
    let curModified = Date.parse(modified);
    if (curModified > lastModified) {
        console.log("Page modified at: " + Date(curModified).toLocaleString());

        // Make dismissable toast with refresh link
        Toastify({
            text: `Page has been updated! Click to refresh.`,
            duration: -1,
            close: true,
            gravity: "bottom",
            position: "center",
            style: {
                background: "rgb(69, 0, 132)",
                color: "white",
                fontSize: "2em"
            },
            onClick: function () {
            window.location.reload();
            }
        }).showToast();

        if (interval) {
            clearInterval(interval);
            console.log("Auto-refresh disabled");
        }

        return;
    }
}

checkPageUpdate(); // Check once on page load
interval = window.setInterval(checkPageUpdate, 30000); // Recheck every 30 seconds
console.log("Auto refresh script loaded");