import { test, expect } from '@playwright/test';
// import { DuckDuckGoHomePage } from '../pages/duckduckgo/home';

test('has title', async ({ page }) => {
  await page.goto('https://playwright.dev/');

  const header = page.locator('text=Playwright'); // role-based locators
  
  await header.fill('Playwright');
  await header.click();

  await header.textContent();

  // await header.getAttribute('href');
  await expect(header).toHaveAttribute('href', '/');

  // Expect a title "to contain" a substring.
  await expect(page).toHaveTitle(/Playwright/);
});

test('get started link', async ({ page }) => {
  await page.goto('https://playwright.dev/');

  // Click the get started link.
  await page.getByRole('link', { name: 'Get started' }).click();

  // Expects page to have a heading with the name of Installation.
  await expect(page.getByRole('heading', { name: 'Installation' })).toBeVisible();
});

// test.describe('DuckDuckGo scenario', () => {
//
//   /**
//   Open Google Chrome
//   Navigate to [https://duckduckgo.com/]
//   Assert that the page title is [Google]
//   Close Google Chrome
//   */
//
//   test('DuckDuckGo title test', async ({ page }) => {
//     const homePage = new DuckDuckGoHomePage(page);
//     await homePage.navigate();
//
//     // Assert that the page title is "Google"
//     await expect(page).toHaveTitle('Google');
//   });
//
//   /**
//    Open Google Chrome
//     Navigate to [https://duckduckgo.com/]
//     Assert that the DuckDuckGo logo is displayed
//     Close Google Chrome
//   */
//
//   test('DuckDuckGo logo test', async ({ page }) => {
//     const homePage = new DuckDuckGoHomePage(page);
//     await homePage.navigate();
//
//     // Assert that the DuckDuckGo logo is displayed
//     await homePage.assertLogoIsDisplayed();
//     // await expect(logo).toHaveScreenshot();
//   });
//
// });
