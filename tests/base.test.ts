import { test as base } from '@playwright/test';
import { Actor } from '../src/screenplay/actors/Actor';
import { BrowseTheWeb } from '../src/screenplay/actors/BrowseTheWeb';

export const test = base.extend<{ actor: Actor }>({
    actor: async ({ page }, use) => {
        const actor = Actor.named('Default Actor').whoCan(BrowseTheWeb.using(page));
        await use(actor);
    },
});

export { expect } from '@playwright/test';
