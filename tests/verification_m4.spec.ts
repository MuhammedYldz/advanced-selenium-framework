import { test } from './base.test';
import { Login } from '../src/screenplay/tasks/Login';

test('Actor can login using Task', async ({ actor }) => {
    await actor.attemptsTo(
        Login.withCredentials('tomsmith', 'SuperSecretPassword!')
    );
});
