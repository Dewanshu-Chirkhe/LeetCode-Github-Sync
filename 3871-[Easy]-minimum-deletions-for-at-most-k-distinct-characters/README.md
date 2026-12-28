# Minimum Deletions for At Most K Distinct Characters

🔗 https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

## 📘 Problem
You are given a string s consisting of lowercase English letters, and an integer k.

Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.

Return the minimum number of deletions required to achieve this.

## 🧪 Examples
```
Example 1:
  Input:  s = &quot;abc&quot;, k = 2
  Output: 1
  Explanation: s has three distinct characters: &#39;a&#39;, &#39;b&#39; and &#39;c&#39;, each with a frequency of 1.
	Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from the string.
	For example, removing all occurrences of &#39;c&#39; results in at most k distinct characters. Thus, the answer is 1.

Example 2:
  Input:  s = &quot;aabb&quot;, k = 2
  Output: 0
  Explanation: s has two distinct characters (&#39;a&#39; and &#39;b&#39;) with frequencies of 2 and 2, respectively.
	Since we can have at most k = 2 distinct characters, no deletions are required. Thus, the answer is 0.

Example 3:
  Input:  s = &quot;yyyzz&quot;, k = 1
  Output: 2
  Explanation: s has two distinct characters (&#39;y&#39; and &#39;z&#39;) with frequencies of 3 and 2, respectively.
	Since we can have at most k = 1 distinct character, remove all occurrences of any one character from the string.
	Removing all &#39;z&#39; results in at most k distinct characters. Thus, the answer is 2.
```

## 📐 Constraints
```
1 <= s.length <= 16
	1 <= k <= 16
	s consists only of lowercase English letters.
```

## 🧠 Approach
- Identify core logic
- Use proper data structure
- Optimize traversal
- Return result

## ⏱️ Complexity
- Time: O(N)
- Space: O(1)

## 📊 Stats
- Runtime: 3 ms
- Memory: 41.4 MB
