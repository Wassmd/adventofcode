import static org.junit.Assert.assertEquals;
import com.paxier.year2015.day01.PartOne;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import org.junit.Test;

public class PartOneTest {
  PartOne partOne = new PartOne();

  @Test
  public void testPartOne() {
    assertEquals(0, partOne.partOne("(())"));
    assertEquals(0, partOne.partOne("()()"));
    assertEquals(3, partOne.partOne("((("));
    assertEquals(3, partOne.partOne("(()(()("));
    assertEquals(-1, partOne.partOne("())"));
    assertEquals(-3, partOne.partOne(")))"));
    assertEquals(-3, partOne.partOne(")())())"));
  }

  @Test
  public void testPartTwo() {
    assertEquals(1, partOne.partTwo(")"));
    assertEquals(5, partOne.partTwo("()())"));
    assertEquals(5, partOne.partTwo("()())"));
    ;
    assertEquals(1771, partOne.partTwo(inputFromFile()));
  }

  private String inputFromFile() {
    try {
      Path path = Paths.get(Objects.requireNonNull(getClass().getClassLoader()
              .getResource("input/year2015/day01/day01.txt"))
          .toURI());
      return Files.readString(path);
    } catch (Exception e) {
      throw new RuntimeException("Failed to read file", e);
    }
  }
}
