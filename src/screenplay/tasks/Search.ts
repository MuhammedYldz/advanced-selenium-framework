import { Performable } from '../Performable';
import { Actor } from '../actors/Actor';
import { Navigate } from '../interactions/Navigate';
import { Enter } from '../interactions/Enter';
import { Press } from '../interactions/Press';
import { DuckDuckGoUI } from '../ui/DuckDuckGoUI';

export class Search implements Performable {
    constructor(private query: string) {}

    static for(query: string): Search {
        return new Search(query);
    }

    async performAs(actor: Actor): Promise<void> {
        await actor.attemptsTo(
            Navigate.to(DuckDuckGoUI.URL),
            Enter.value(this.query).into(DuckDuckGoUI.SEARCH_BOX),
            Press.key('Enter').on(DuckDuckGoUI.SEARCH_BOX)
        );
    }
}
