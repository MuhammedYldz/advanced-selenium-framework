import { Actor } from '../actors/Actor';
import { Performable } from '../Performable';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Press implements Performable {
    private target: string | undefined;

    constructor(private key: string) {}

    static key(key: string): Press {
        return new Press(key);
    }

    on(target: string): Press {
        this.target = target;
        return this;
    }

    async performAs(actor: Actor): Promise<void> {
        const page = actor.abilityTo(BrowseTheWeb).getPage();
        if (this.target) {
            console.log(`Actor presses ${this.key} on ${this.target}`);
            await page.press(this.target, this.key);
        } else {
            console.log(`Actor presses ${this.key}`);
            await page.keyboard.press(this.key);
        }
    }
}
