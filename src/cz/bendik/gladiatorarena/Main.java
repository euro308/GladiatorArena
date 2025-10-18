package cz.bendik.gladiatorarena;

import cz.bendik.gladiatorarena.businesslogic.Arena;
import cz.bendik.gladiatorarena.presentation.ArenaCLI;

public class Main {
    public static void main(String[] args) {

        Arena arena = new Arena();
        ArenaCLI cli = new ArenaCLI(arena);
        cli.menu();
    }
}