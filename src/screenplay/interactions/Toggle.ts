import { Actor } from '../actors/Actor';
import { Performable } from '../Performable';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Toggle implements Performable {
    constructor(private selector: string) {}

    static on(selector: string): Toggle {
        return new Toggle(selector);
    }

    async performAs(actor: Actor): Promise<void> {
        console.log(`Actor toggles ${this.selector}`);
        const page = actor.abilityTo(BrowseTheWeb).getPage();
        const isChecked = await page.isChecked(this.selector);
        if (isChecked) {
            await page.uncheck(this.selector);
        } else {
            await page.check(this.selector);
        }
    }
}
