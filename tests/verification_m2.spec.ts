import { test } from './base.test';
import { Navigate } from '../src/screenplay/interactions/Navigate';
import { Enter } from '../src/screenplay/interactions/Enter';
import { Click } from '../src/screenplay/interactions/Click';

test('Actor can perform basic interactions', async ({ actor }) => {
    await actor.attemptsTo(
        Navigate.to('https://the-internet.herokuapp.com/login'),
        Enter.value('tomsmith').into('#username'),
        Enter.value('SuperSecretPassword!').into('#password'),
        Click.on('button[type="submit"]')
    );
    // Just verifying it runs without error for now, as M2 is about Interaction Layer
});
