import { Question } from '../Question';
import { Actor } from '../actors/Actor';
import { BrowseTheWeb } from '../actors/BrowseTheWeb';

export class CheckboxState {
    static of(selector: string): Question<boolean> {
        return {
            answeredBy: async (actor: Actor) => {
                return await actor.abilityTo(BrowseTheWeb).getPage().isChecked(selector);
            }
        };
    }
}
