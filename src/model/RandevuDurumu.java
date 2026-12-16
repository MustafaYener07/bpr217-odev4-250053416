package model;

public enum RandevuDurumu {
    BEKLIYOR(false),
    MUAYENEDE(false),
    TAMAMLANDI(true),
    GELMEDI(true);

    private final boolean kapali;

    RandevuDurumu(boolean kapali) {
        this.kapali = kapali;
    }

    public boolean kapandiMi() {
        return kapali;
    }
}
