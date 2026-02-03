import { Performable } from '../Performable';
import { Actor } from '../actors/Actor';
import { Navigate } from '../interactions/Navigate';
import { Enter } from '../interactions/Enter';
import { Click } from '../interactions/Click';
import { LoginUI } from '../ui/LoginUI';

export class Login implements Performable {
    constructor(private user: string, private pass: string) {}

    static withCredentials(user: string, pass: string): Login {
        return new Login(user, pass);
    }

    async performAs(actor: Actor): Promise<void> {
        await actor.attemptsTo(
            Navigate.to(LoginUI.URL),
            Enter.value(this.user).into(LoginUI.USERNAME_FIELD),
            Enter.value(this.pass).into(LoginUI.PASSWORD_FIELD),
            Click.on(LoginUI.LOGIN_BUTTON)
        );
    }
}
