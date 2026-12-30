<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/N">N. Max Subsequence</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number $$$N$$$ and a string $$$S$$$ of size $$$N$$$. Determine the maximum possible size of the sub-sequence $$$T$$$ derived from $$$S$$$ such that no two adjacent characters in $$$T$$$ are the same.</p><p><span class="tex-font-style-bf">Note:</span> <span class="tex-font-style-bf">A subsequence</span> is a sequence that can be derived from another sequence by deleting some elements without changing the order of the remaining elements.</p><p><span class="tex-font-style-bf">For example:</span> The list of all <span class="tex-font-style-bf">subsequence</span> for the word "apple" would be "a", "ap", "al", "ae", "app", "apl", "ape", "ale", "appl", "appe", "aple", "apple", "p", "pp", "pl", "pe", "ppl", "ppe", "ple", "pple", "l", "le", "e".</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>The first line contains a number $$$N$$$ $$$( 1\le N \le 10^5 )$$$ denoting the size of the string.</p><p>The second line contains a string $$$S$$$ consists of lowercase English letters.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print a single line containing one number that represents the <span class="tex-font-style-bf">maximum</span> size of the <span class="tex-font-style-bf">subsequence</span> that satisfies the provided condition.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
5
ababb

<strong>Output:</strong>
4

</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>Test 1 : all <span class="tex-font-style-bf">subsequence</span> strings such that no two adjacent characters in it is the same.</p><ul> <li> a </li><li> b </li><li> ab </li><li> aba </li><li> abab </li><li> bab </li><li> ba </li></ul><p>so the greatest one is <span class="tex-font-style-bf">"abab"</span> and its size 4 so the answer is 4.</p>
