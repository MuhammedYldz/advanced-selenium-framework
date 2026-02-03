import { Question } from '../Question';
import { Actor } from '../actors/Actor';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class Text {
    static of(selector: string): Question<string> {
        return {
            answeredBy: async (actor: Actor) => {
                const text = await actor.abilityTo(BrowseTheWeb).getPage().textContent(selector);
                return text?.trim() || '';
            }
        };
    }
}
