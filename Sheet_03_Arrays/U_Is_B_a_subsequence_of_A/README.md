<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/U">U. Is B a subsequence of A ?</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p><span class="tex-font-style-bf">a sub sequence</span> is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.</p><p>IF array = <span class="tex-font-style-bf">[1,6,3 , 7]</span> then the <span class="tex-font-style-bf">some subsequences</span> are <span class="tex-font-style-bf"> [1,3,7] , [6,7] , [1] , [6,3,7] , [1,7] </span> . </p><p>Something like <span class="tex-font-style-bf">[3,1]</span> and <span class="tex-font-style-bf">[6 , 7 , 1]</span> would not be sub sequences of the array <span class="tex-font-style-bf">[1,6,3 , 7]</span>.</p><p>Given <span class="tex-font-style-bf">2</span> numbers $$$N$$$, $$$M$$$ and <span class="tex-font-style-bf">2</span> arrays $$$A$$$ consists of $$$N$$$ numbers and $$$B$$$ consists of $$$M$$$ numbers. Determine whether $$$B$$$ is a <span class="tex-font-style-bf">sub-sequence</span> of $$$A$$$ or <span class="tex-font-style-bf">not</span>.</p><p><span class="tex-font-style-bf">Note:</span> The array $$$B$$$ is called a <span class="tex-font-style-bf">sub-sequence</span> of $$$A$$$ if it's possible to <span class="tex-font-style-bf">remove</span> zero or some elements from $$$A$$$ to get $$$B$$$.</p><p><span class="tex-font-style-bf">For example:</span> if $$$A$$$=[<span class="tex-font-style-bf">1,4,7</span>], and $$$B$$$ is [<span class="tex-font-style-bf">1</span>], [<span class="tex-font-style-bf">1,4</span>], [<span class="tex-font-style-bf">1,7</span>],[<span class="tex-font-style-bf">1,4,7</span>] or [<span class="tex-font-style-bf">4,7</span>] then $$$B$$$ is a <span class="tex-font-style-bf">sub-sequence</span> of $$$A$$$.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers $$$N, M$$$ $$$(1\le N \le 10^4, 1 \le M \le N)$$$ , the sizes of arrays $$$A$$$ and $$$B$$$ respectively.</p><p>Second line contains $$$N$$$ numbers $$$(1 \le A_i \le 10^9)$$$ elements of array $$$A$$$.</p><p>Third line contains $$$M$$$ numbers $$$(1 \le B_i \le 10^9)$$$ elements of array $$$B$$$.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print "<span class="tex-font-style-bf">YES</span>" (without the quotes), if $$$B$$$ is a <span class="tex-font-style-bf">sub-sequence</span> of $$$A$$$ otherwise, print "<span class="tex-font-style-bf">NO</span>" (without the quotes). </p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 2
1 4 7
1 7

<strong>Output:</strong>
YES

</pre>

