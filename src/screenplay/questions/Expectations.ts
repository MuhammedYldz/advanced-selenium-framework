import { expect } from '@playwright/test';

export class Equals {
    static to(expected: any) {
        return async (actual: any) => {
             expect(actual).toEqual(expected);
        }
    }
}

export class Includes {
    static text(expected: string) {
        return async (actual: string) => {
            expect(actual).toContain(expected);
        }
    }
}
