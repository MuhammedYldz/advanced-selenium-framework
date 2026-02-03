import { Actor } from '../actors/Actor';
import { Performable } from '../Performable';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Enter implements Performable {
    constructor(private value: string, private selector: string) {}

    static value(value: string): EnterBuilder {
        return new EnterBuilder(value);
    }

    async performAs(actor: Actor): Promise<void> {
        console.log(`Actor enters '${this.value}' into ${this.selector}`);
        await actor.abilityTo(BrowseTheWeb).getPage().fill(this.selector, this.value);
    }
}

class EnterBuilder {
    constructor(private value: string) {}
    into(selector: string): Enter {
        return new Enter(this.value, selector);
    }
}
