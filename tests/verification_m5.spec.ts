import { test } from './base.test';
import { Login } from '../src/screenplay/tasks/Login';
import { See } from '../src/screenplay/questions/See';
import { Text } from '../src/screenplay/questions/Text';
import { Includes } from '../src/screenplay/questions/Expectations';
import { LoginUI } from '../src/screenplay/ui/LoginUI';

test('Actor can ask questions and verify state', async ({ actor }) => {
    await actor.attemptsTo(
        Login.withCredentials('tomsmith', 'SuperSecretPassword!')
    );

    await actor.should(
        See.that(Text.of(LoginUI.SUCCESS_MESSAGE), Includes.text('You logged into a secure area!'))
    );
});
