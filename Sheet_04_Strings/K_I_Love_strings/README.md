<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/K">K. I Love strings</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 2 seconds &nbsp;|&nbsp; <strong>Memory Limit:</strong> 64 megabytes</p>

<div><p>Given two strings <span class="tex-span"><i>S</i></span> and <span class="tex-span"><i>T</i></span>. Print a new string that contains the following:</p><ol> <li> The first letter of the string <span class="tex-span"><i>S</i></span> followed by the first letter of the string <span class="tex-span"><i>T</i></span>. </li><li> the second letter of the string <span class="tex-span"><i>S</i></span> followed by the second letter of the string <span class="tex-span"><i>T</i></span>. </li><li> and so on... </li></ol> In other words, the new string should be ( <span class="tex-span"><i>S</i><sub class="lower-index">0</sub></span> + <span class="tex-span"><i>T</i><sub class="lower-index">0</sub></span> + <span class="tex-span"><i>S</i><sub class="lower-index">1</sub></span> + <span class="tex-span"><i>T</i><sub class="lower-index">1</sub></span> + .... ).<p><span class="tex-font-style-bf">Note:</span> If the length of <span class="tex-span"><i>S</i></span> is greater than the length of <span class="tex-span"><i>T</i></span> then you have to add the rest of <span class="tex-span"><i>S</i></span> letters at the end of the new string and <span class="tex-font-style-bf">vice versa</span>.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>The first line contains a number <span class="tex-span"><i>N</i></span> <span class="tex-span">(1 ≤ <i>N</i> ≤ 50)</span> the number of test cases.</p><p>Each of the <span class="tex-span"><i>N</i></span> following lines contains two string <span class="tex-span"><i>S</i>, <i>T</i></span> <span class="tex-span">(1 ≤ |<i>S</i>|, |<i>T</i>| ≤ 50)</span> consists of <span class="tex-font-style-bf">lower</span> and <span class="tex-font-style-bf">upper</span> English letters.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each test case, print the required string.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
2ipAsu ccsitey gpt
<strong>Output:</strong>
icpcAssiutegypt
</pre>

