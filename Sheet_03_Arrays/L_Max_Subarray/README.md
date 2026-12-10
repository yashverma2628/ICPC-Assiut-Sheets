<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/L">L. Max Subarray</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p><span class="tex-font-style-bf">A sub-array</span> of array is an array composed from a contiguous block of the original array's elements.</p><p><span class="tex-font-style-bf">In other words</span> A sub-array <span class="tex-font-style-bf">A[i-j]</span>, where <span class="tex-span">(1 ≤ <i>i</i> ≤ <i>j</i> ≤ <i>N</i>)</span>, is a sequence of integers <span class="tex-font-style-bf"><span class="tex-span"><i>A</i><sub class="lower-index"><i>i</i></sub></span>, <span class="tex-span"><i>A</i><sub class="lower-index"><i>i</i> + 1</sub></span>, ..., <span class="tex-span"><i>A</i><sub class="lower-index"><i>j</i></sub></span></span>.</p><p>For Example :</p><p>IF array = <span class="tex-font-style-bf">[1,6,3,7]</span> then the <span class="tex-font-style-bf">subarrays</span> are <span class="tex-font-style-bf"> [1] , [6] , [3] , [7] , [1,6] , [6,3],[3,7], [1,6,3] , [6,3,7] , [1,6,3,7] </span> . </p><p>Something like <span class="tex-font-style-bf">[1,3]</span> would not be a sub-array as it's not a contiguous subsection of the original array.</p><p>Given a number <span class="tex-span"><i>N</i></span> and an array <span class="tex-span"><i>A</i></span> of <span class="tex-span"><i>N</i></span> numbers. Print the <span class="tex-font-style-bf">maximum</span> number of every sub-array separated by space.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains a number <span class="tex-span"><i>T</i></span> <span class="tex-span">(1 ≤ <i>T</i> ≤ 5)</span> number of test cases.</p><p>Each test case contains two lines: </p><ul> <li> First line contains a number <span class="tex-span"><i>N</i></span> <span class="tex-span">(1 ≤ <i>N</i> ≤ 100)</span> number of elements. </li><li> Second line contains <span class="tex-span"><i>N</i></span> numbers <span class="tex-span">( - 10<sup class="upper-index">5</sup> ≤ <i>A</i><sub class="lower-index"><i>i</i></sub> ≤ 10<sup class="upper-index">5</sup>)</span>. </li></ul>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each test case print a single line contains the <span class="tex-font-style-bf">maximum</span> number of every sub-array separated by space.</p><p><span class="tex-font-style-bf">print the answer in any order</span>.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
241 6 3 733 1 2
<strong>Output:</strong>
1 6 3 7 6 6 7 6 7 73 3 3 1 2 2 
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>First Case : </p><p>All Sub arrays are : </p><p><span class="tex-font-style-bf"> [1] , [6] , [3] , [7] , [1,6] , [6,3],[3,7], [1,6,3] , [6,3,7] , [1,6,3,7] </span></p><p>- Sub-array <span class="tex-font-style-bf"> [1] </span> it maximum number is <span class="tex-font-style-bf">1</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [6] </span> it maximum number is <span class="tex-font-style-bf">6</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [3] </span> it maximum number is <span class="tex-font-style-bf">3</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [7] </span> it maximum number is <span class="tex-font-style-bf">7</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [1,6] </span> it maximum number is <span class="tex-font-style-bf">6</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [6,3] </span> it maximum number is <span class="tex-font-style-bf">6</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [3,7] </span> it maximum number is <span class="tex-font-style-bf">7</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [1,6,3] </span> it maximum number is <span class="tex-font-style-bf">6</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [6,3,7] </span> it maximum number is <span class="tex-font-style-bf">7</span>. </p><p>- Sub-array <span class="tex-font-style-bf"> [1,6,3,7] </span> it maximum number is <span class="tex-font-style-bf">7</span>. </p><p>so the maximum numbers are <span class="tex-font-style-bf"> [ 1,6,3,7,6,6,7,6,7,7] </span> <span class="tex-font-style-bf">you can print them in any order</span>. </p>
