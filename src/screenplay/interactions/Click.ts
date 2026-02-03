import { Actor } from '../actors/Actor';
import { Performable } from '../Performable';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Click implements Performable {
    constructor(private selector: string) {}

    static on(selector: string): Click {
        return new Click(selector);
    }

    async performAs(actor: Actor): Promise<void> {
        console.log(`Actor clicks on ${this.selector}`);
        await actor.abilityTo(BrowseTheWeb).getPage().click(this.selector);
    }
}
