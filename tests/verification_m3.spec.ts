import { test } from './base.test';
import { Navigate } from '../src/screenplay/interactions/Navigate';
import { Enter } from '../src/screenplay/interactions/Enter';
import { Click } from '../src/screenplay/interactions/Click';
import { LoginUI } from '../src/screenplay/ui/LoginUI';

test('Actor can use LoginUI constants', async ({ actor }) => {
    await actor.attemptsTo(
        Navigate.to(LoginUI.URL),
        Enter.value('tomsmith').into(LoginUI.USERNAME_FIELD),
        Enter.value('SuperSecretPassword!').into(LoginUI.PASSWORD_FIELD),
        Click.on(LoginUI.LOGIN_BUTTON)
    );
});
