<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/P">P. Minimize Number</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number <span class="tex-span"><i>N</i></span> and an array <span class="tex-span"><i>A</i></span> of <span class="tex-span"><i>N</i></span> <span class="tex-font-style-bf">positive</span> numbers. Print <span class="tex-font-style-bf">maximum</span> possible operations that can be performed. </p><p>The operation is as follows: if all numbers are <span class="tex-font-style-bf">even</span> then divide each of them by <span class="tex-font-style-bf">2</span> otherwise, you can not perform any more operations.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains a number <span class="tex-span"><i>N</i></span> <span class="tex-span">(1 ≤ <i>N</i> ≤ 200)</span> number of elements.</p><p>Second line contains <span class="tex-span"><i>N</i></span> numbers (1 <span class="tex-span"> ≤ </span> <span class="tex-span"><i>A</i><sub class="lower-index"><i>i</i></sub></span> <span class="tex-span"> ≤ </span> <span class="tex-span">10<sup class="upper-index">9</sup></span>).</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the <span class="tex-font-style-bf">maximum</span> possible number of operations that can be performed.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
38 12 40
<strong>Output:</strong>
2
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>First example:</p><p>Initially, [<span class="tex-font-style-bf">8,12,40</span>] are written on the blackboard. Since all those integers are even, You can perform the operation.</p><p>After the operation is performed once, [<span class="tex-font-style-bf">4,6,20</span>] are written on the blackboard. Since all those integers are again even, You can perform the operation.</p><p>After the operation is performed twice, [<span class="tex-font-style-bf">2,3,10</span>] are written on the blackboard. Now, there is an odd number <span class="tex-font-style-bf">3</span> on the blackboard, so you cannot perform the operation any more.</p><p>Thus, you can perform the operation at most twice.</p><p>Second example:</p><p>Since there is an odd number <span class="tex-font-style-bf">5</span> on the blackboard already in the beginning, You cannot perform the operation at all.</p>
