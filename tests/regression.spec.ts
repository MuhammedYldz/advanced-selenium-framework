import { test } from './base.test';
import { Login } from '../src/screenplay/tasks/Login';
import { See } from '../src/screenplay/questions/See';
import { Text } from '../src/screenplay/questions/Text';
import { Includes, Equals } from '../src/screenplay/questions/Expectations';
import { LoginUI } from '../src/screenplay/ui/LoginUI';
import { CheckboxesUI } from '../src/screenplay/ui/CheckboxesUI';
import { Navigate } from '../src/screenplay/interactions/Navigate';
import { Toggle } from '../src/screenplay/interactions/Toggle';
import { CheckboxState } from '../src/screenplay/questions/CheckboxState';

test.describe('Regression Suite', () => {
    test('Login Test', async ({ actor }) => {
        await actor.attemptsTo(
            Login.withCredentials('tomsmith', 'SuperSecretPassword!')
        );
        await actor.should(
            See.that(Text.of(LoginUI.SUCCESS_MESSAGE), Includes.text('You logged into a secure area!'))
        );
    });

    test('Checkbox Toggle Test', async ({ actor }) => {
        await actor.attemptsTo(
            Navigate.to(CheckboxesUI.URL)
        );

        // Checkbox 1 is initially unchecked. Toggle it to check.
        await actor.attemptsTo(
            Toggle.on(CheckboxesUI.CHECKBOX_1)
        );

        await actor.should(
            See.that(CheckboxState.of(CheckboxesUI.CHECKBOX_1), Equals.to(true))
        );

        // Checkbox 2 is initially checked. Toggle it to uncheck.
        await actor.attemptsTo(
            Toggle.on(CheckboxesUI.CHECKBOX_2)
        );

        await actor.should(
            See.that(CheckboxState.of(CheckboxesUI.CHECKBOX_2), Equals.to(false))
        );
    });
});
