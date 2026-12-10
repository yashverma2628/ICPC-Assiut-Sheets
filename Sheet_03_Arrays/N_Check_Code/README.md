<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/N">N. Check Code</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given two numbers <span class="tex-span"><i>A</i>, <i>B</i></span> and a code <span class="tex-span"><i>S</i></span> consisting of digits (<span class="tex-font-style-bf">0,1,2,...,9</span>) and a symbol '-'.</p><p>Determine if the code follows the following rules or not: </p><ul> <li> The <span class="tex-font-style-bf">position</span> <span class="tex-span"><i>A</i> + 1</span> in the code is the symbol '-'. </li><li> All other characters are one of the following <span class="tex-font-style-bf">digits</span>: (<span class="tex-font-style-bf">0,1,2,...,9</span>). </li></ul></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers <span class="tex-span"><i>A</i>, <i>B</i></span> <span class="tex-span">(1 ≤ <i>A</i>, <i>B</i> ≤ 10)</span>.</p><p>Second line contains <span class="tex-span"><i>S</i></span> <span class="tex-span">(|<i>S</i>| = <i>A</i> + <i>B</i> + 1)</span> and consists of '-' and digits from 0 through 9.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print "<span class="tex-font-style-bf">Yes</span>" if the code <span class="tex-span"><i>S</i></span> follows the above rules otherwise, print "<span class="tex-font-style-bf">No</span>".</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 3269-665
<strong>Output:</strong>
Yes
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>First example:</p><p>The (A+1)-th character of code is '-', and the other characters are digits from '<span class="tex-font-style-bf">0</span>' through '<span class="tex-font-style-bf">9</span>', so it follows the format.</p>
