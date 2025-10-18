from playwright.sync_api import sync_playwright

def run(playwright):
    browser = playwright.chromium.launch(headless=True)
    page = browser.new_page()
    # Using filepath:// to open the local HTML file
    page.goto(f"file:///app/prompt_lab/index.html")
    page.screenshot(path="jules-scratch/verification/main_page.png")
    browser.close()

with sync_playwright() as playwright:
    run(playwright)
