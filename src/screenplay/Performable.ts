import { Actor } from './actors/Actor';

export interface Performable {
    performAs(actor: Actor): Promise<void>;
}
