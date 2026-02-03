import { Actor } from '../actors/Actor';
import { Performable } from '../Performable';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Navigate implements Performable {
    constructor(private url: string) {}

    static to(url: string): Navigate {
        return new Navigate(url);
    }

    async performAs(actor: Actor): Promise<void> {
        console.log(`Actor navigates to ${this.url}`);
        await actor.abilityTo(BrowseTheWeb).getPage().goto(this.url);
    }
}
