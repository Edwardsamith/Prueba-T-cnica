package edwardramirez.application.result;

import lombok.Data;

public @Data class Unit {

    public static Unit value() {
        return new Unit();
    }

}
