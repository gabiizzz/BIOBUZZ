import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(6.7093, 135.3848, 90);
    private final Pose path1 = poseFactory.of(58.5, 130, 90);
    private final Pose path1Control1 = poseFactory.of(38.5042, 110.7696, 0);
    private final Pose point2Start = poseFactory.of(58.5, 130, 90);
    private final Pose point2 = poseFactory.of(9.4573, 116.6908, 180);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).constant(path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
}

