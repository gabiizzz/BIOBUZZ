import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(82.5, 130, 90);
    private final Pose point1 = poseFactory.of(132.5786, 43.7345, 0);
    private final Pose point1Control1 = poseFactory.of(132.0997, 126.0891, 0);
    private final Pose point1Control2 = poseFactory.of(92.5594, 31.9445, 0);

    public Path path1() {
        return Paths.curve(start, point1Control1, point1Control2, point1).linear(start, point1);
    }
}

