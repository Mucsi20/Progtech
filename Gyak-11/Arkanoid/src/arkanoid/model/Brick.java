package arkanoid.model;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class Brick extends Sprite {

    private int type;
    private Boolean hitable;

    Brick(Position position, Size size, int type) {
        super(position, size);
        this.type = type;
        this.hitable = true;
    }

    public int getType() {
        return type;
    }
    public void hit(){
        if(this.type > 0 && this.hitable){
            this.hitable = false;
            ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

            Runnable task = () -> {
                this.type -= 1;
                this.hitable = true;
            };
            scheduler.schedule(task, 20, TimeUnit.MILLISECONDS);

            scheduler.shutdown();
        }
    }
}
