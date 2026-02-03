import { Actor } from '../actors/Actor';
import { Question } from '../Question';
import { Performable } from '../Performable';

export class See<T> implements Performable {
    constructor(private question: Question<T>, private expectation: (actual: T) => Promise<void>) {}

    static that<T>(question: Question<T>, expectation: (actual: T) => Promise<void>): See<T> {
        return new See(question, expectation);
    }

    async performAs(actor: Actor): Promise<void> {
        const answer = await actor.asks(this.question);
        await this.expectation(answer);
    }
}
