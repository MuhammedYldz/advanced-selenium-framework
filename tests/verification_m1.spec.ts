import { test } from './base.test';
import { BrowseTheWeb } from '../src/screenplay/actors/BrowseTheWeb';

test('Actor can browse the web', async ({ actor }) => {
    const page = actor.abilityTo(BrowseTheWeb).getPage();
    await page.goto('https://the-internet.herokuapp.com/');
    console.log('Actor successfully navigated to ' + page.url());
});
