import { Ability } from './Ability';
import { Performable } from '../Performable';
import { Question } from '../Question';

export class Actor {
    private abilities: Map<string, Ability> = new Map();

    private constructor(public name: string) {}

    static named(name: string): Actor {
        return new Actor(name);
    }

    whoCan(ability: Ability): Actor {
        this.abilities.set(ability.constructor.name, ability);
        return this;
    }

    abilityTo<T extends Ability>(abilityClass: new (...args: any[]) => T): T {
        if (!this.abilities.has(abilityClass.name)) {
            throw new Error(`Actor ${this.name} does not have the ability to ${abilityClass.name}`);
        }
        return this.abilities.get(abilityClass.name) as T;
    }

    async attemptsTo(...tasks: Performable[]): Promise<void> {
        for (const task of tasks) {
            await task.performAs(this);
        }
    }

    async asks<T>(question: Question<T>): Promise<T> {
        return await question.answeredBy(this);
    }

    async should(assertion: Performable): Promise<void> {
        await assertion.performAs(this);
    }
}
