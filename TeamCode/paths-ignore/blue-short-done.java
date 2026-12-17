import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(131.7949, 8.8568, -90);
    private final Pose path1 = poseFactory.of(82.5, 8.7881, -90);
    private final Pose path1Control1 = poseFactory.of(100.9275, 37.6651, 0);
    private final Pose point2Start = poseFactory.of(82.5, 8.7881, -90);
    private final Pose point2 = poseFactory.of(133.5475, 26.3509, 0);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).constant(path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
}

