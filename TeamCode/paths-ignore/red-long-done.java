import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.5, 10, -90);
    private final Pose point1 = poseFactory.of(8.0556, 97.0908, 180);
    private final Pose point1Control1 = poseFactory.of(22.7364, 19.0586, 0);
    private final Pose point1Control2 = poseFactory.of(44.7258, 103.519, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1Control2, point1).linear(start, point1);
    }
}

