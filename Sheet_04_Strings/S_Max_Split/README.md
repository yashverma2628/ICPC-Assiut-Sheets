<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/S">S. Max Split</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a balanced string $$$S$$$ consists of <span class="tex-font-style-bf">['R', 'L']</span> characters. Split it into <span class="tex-font-style-bf">maximum number of strings</span> such that the new strings are also balanced.</p><p><span class="tex-font-style-bf">Note:</span> </p><ul> <li> Balanced strings are those who have <span class="tex-font-style-bf">equal quantities of 'L' and 'R' characters</span>. </li><li> You can not remove or reorder the characters while making the new strings. </li></ul></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line contains a string $$$S$$$ $$$(2 \le |S| \le 1000)$$$ where |S| is the length of the string.</p><p><span class="tex-font-style-bf">It's guaranteed that $$$S$$$ consists of only ['L', 'R'] letters, $$$S$$$ is balanced and $$$|S|$$$ is even</span>.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print maximum number of balanced strings then the balanced strings in any order.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
LLRRLLLRRR

<strong>Output:</strong>
2
LLRR
LLLRRR

</pre>

