# Check If String Is a Prefix of Array

🔗 https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

## 📘 Problem
Given a string s and an array of strings words, determine whether s is a prefix string of words.

A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.

Return true if s is a prefix string of words, or false otherwise.

## 🧪 Examples
```
Example 1:
  Input:  s = &quot;iloveleetcode&quot;, words = [&quot;i&quot;,&quot;love&quot;,&quot;leetcode&quot;,&quot;apples&quot;]
  Output: true
  Explanation: s can be made by concatenating &quot;i&quot;, &quot;love&quot;, and &quot;leetcode&quot; together.

Example 2:
  Input:  s = &quot;iloveleetcode&quot;, words = [&quot;apples&quot;,&quot;i&quot;,&quot;love&quot;,&quot;leetcode&quot;]
  Output: false
  Explanation: It is impossible to make s using a prefix of arr.
```

## 📐 Constraints
```
1 <= words.length <= 100
	1 <= words[i].length <= 20
	1 <= s.length <= 1000
	words[i] and s consist of only lowercase English letters.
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
- Runtime: 11 ms
- Memory: 42.92 MB
