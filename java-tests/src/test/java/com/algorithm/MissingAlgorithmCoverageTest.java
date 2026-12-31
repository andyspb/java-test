package com.algorithm;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;

public class MissingAlgorithmCoverageTest {

  @Rule public final TemporaryFolder temporaryFolder = new TemporaryFolder();

  @Test
  public void insertsNodesAtTheFirstAvailableLevelOrderPosition() {
    BTNode root = new BTNode(1);
    BinaryTreeInsertion.insert(root, 2);
    BinaryTreeInsertion.insert(root, 3);
    BinaryTreeInsertion.insert(root, 4);

    assertEquals(2, root.left.value);
    assertEquals(3, root.right.value);
    assertEquals(4, root.left.left.value);
  }

  @Test
  public void reportsBinaryTreeDepthAndSize() {
    BinaryTreeDepth.Node root = new BinaryTreeDepth.Node(1);
    root.left = new BinaryTreeDepth.Node(2);
    root.left.right = new BinaryTreeDepth.Node(3);
    BinaryTreeDepth tree = new BinaryTreeDepth();

    assertEquals(3, tree.depth(root));
    assertEquals(3, tree.size(root));
    assertEquals(0, tree.depth(null));
  }

  @Test
  public void printsTreeNodesInLevelOrder() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.left.left = new TreeNode(4);
    ByteArrayOutputStream output = new ByteArrayOutputStream();
    PrintStream original = System.out;

    try {
      System.setOut(new PrintStream(output));
      BinaryTreePrintLevelOrder.printLevelOrder(root);
    } finally {
      System.setOut(original);
    }

    assertEquals("1 2 3 4", output.toString().replaceAll("\\s+", " ").trim());
  }

  @Test
  public void findsSmallestStringAfterRemovingOneCharacter() {
    assertEquals("abcd", LexicographicallySmallestString.removeOneCharacter("abczd"));
    assertEquals("abcd", LexicographicallySmallestString.removeOneCharacter("abcde"));
    assertEquals("", LexicographicallySmallestString.removeOneCharacter(""));
  }

  @Test
  public void countsOnlyRepeatedCharacters() {
    Map<Character, Integer> expected = new HashMap<>();
    expected.put('t', 2);

    assertEquals(expected, PrintDuplicatesInString.findDuplicateCounts("test"));
    assertTrue(PrintDuplicatesInString.findDuplicateCounts("abc").isEmpty());
  }

  @Test
  public void countsWordsAcrossLinesAndWhitespace() throws Exception {
    Path file = temporaryFolder.newFile("words.txt").toPath();
    Files.write(file, Arrays.asList("red blue", "blue   green", "red"));

    Map<String, Integer> expected = new HashMap<>();
    expected.put("red", 2);
    expected.put("blue", 2);
    expected.put("green", 1);

    assertEquals(expected, NumOfWords.countWords(file));
  }

  @Test
  public void reversesStringsWithBothImplementations() {
    assertEquals("olleh", ReverseString.reverse("hello"));
    assertEquals("", ReverseString.reverse(""));
    assertEquals("olleh", ReverseStringArrayList.reverse("hello"));
  }

  @Test
  public void swapsArrayValues() {
    int[] values = {5, 6};

    Swapper.swap(values, 0, 1);

    assertArrayEquals(new int[] {6, 5}, values);
  }

  @Test
  public void listsSubstringsInStartIndexOrder() {
    assertEquals(
        Arrays.asList("a", "ab", "abc", "b", "bc", "c"),
        SubstringsOfStringMain.allSubstrings("abc"));
    assertTrue(SubstringsOfStringMain.allSubstrings("").isEmpty());
  }

  @Test
  public void sumsArrayValuesWithForkJoinSolver() {
    Solver solver = new Solver(new int[] {3, -2, 7, 4});
    ForkJoinPool pool = new ForkJoinPool();
    try {
      pool.invoke(solver);
    } finally {
      pool.shutdown();
    }

    assertEquals(12L, solver.getResult());
  }

  @Test
  public void sortsWithTheIterativeHeapImplementation() {
    int[] values = {4, 1, 4, -2, 0};

    HeapSortIterative.sort(values);

    assertArrayEquals(new int[] {-2, 0, 1, 4, 4}, values);
  }
}
