<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/I">I. Smallest Pair</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number <span class="tex-span"><i>N</i></span> and an array <span class="tex-span"><i>A</i></span> of <span class="tex-span"><i>N</i></span> numbers. Print <span class="tex-font-style-bf">the smallest</span> possible result of <span class="tex-span"><i>A</i><sub class="lower-index"><i>i</i></sub></span> + <span class="tex-span"><i>A</i><sub class="lower-index"><i>j</i></sub></span> + <span class="tex-font-style-bf"><span class="tex-span"><i>j</i></span></span> - <span class="tex-font-style-bf"><span class="tex-span"><i>i</i></span></span> , where <span class="tex-font-style-bf">1</span> <span class="tex-span"> ≤ </span> <span class="tex-font-style-bf">i</span> &lt; <span class="tex-font-style-bf">j</span> <span class="tex-span"> ≤ </span> <span class="tex-font-style-bf"><span class="tex-span"><i>N</i></span></span>.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>The first line contains a number <span class="tex-span"><i>T</i></span> <span class="tex-span">(1 ≤ <i>T</i> ≤ 100)</span> number of test cases. </p><p>Each test case contains two lines: </p><ul> <li> The first line consists a number <span class="tex-span"><i>N</i></span> <span class="tex-span">(2 ≤ <i>N</i> ≤ 100)</span> number of elements. </li><li> The second line contains <span class="tex-span"><i>N</i></span> numbers <span class="tex-span">( - 10<sup class="upper-index">6</sup> ≤ <i>A</i><sub class="lower-index"><i>i</i></sub> ≤ 10<sup class="upper-index">6</sup>)</span>. </li></ul>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each test case print a single line contains <span class="tex-font-style-bf">the smallest</span> possible sum for the corresponding test case.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
1420 1 9 4
<strong>Output:</strong>
7
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>First Case : </p><p>All possibles <span class="tex-font-style-bf"> (i,j) </span> where (<span class="tex-font-style-bf">1</span> <span class="tex-span"> ≤ </span> <span class="tex-font-style-bf">i</span> &lt; <span class="tex-font-style-bf">j</span> <span class="tex-span"> ≤ </span> <span class="tex-font-style-bf"><span class="tex-span"><i>N</i></span></span>) are :</p><p><span class="tex-font-style-bf">i = 1 , j = 2</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">1</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">2</sub></span> + j - i = 20 + 1 + 2-1 = 22</span>.</p><p><span class="tex-font-style-bf">i = 1 , j = 3</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">1</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">3</sub></span> + j - i = 20 + 9 + 3-1 = 31</span>.</p><p><span class="tex-font-style-bf">i = 1 , j = 4</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">1</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">4</sub></span> + j - i = 20 + 4 + 4-1 = 27</span>.</p><p><span class="tex-font-style-bf">i = 2 , j = 3</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">2</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">3</sub></span> + j - i = 1 + 9 + 3-2 = 11</span>.</p><p><span class="tex-font-style-bf">i = 2 , j = 4</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">2</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">4</sub></span> + j - i = 1 + 4 + 4-2 = 7</span>.</p><p><span class="tex-font-style-bf">i = 3 , j = 4</span> then result = <span class="tex-font-style-bf"><span class="tex-span"><i>a</i><sub class="lower-index">3</sub></span> + <span class="tex-span"><i>a</i><sub class="lower-index">4</sub></span> + j - i = 9 + 4 + 4-3 = 14</span>.</p><p>So the smallest possible result is <span class="tex-font-style-bf">7</span>.</p>
