<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219774/problem/X">X. 8 Neighbors</a></h2>
<h3>Sheet #3 (Arrays) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given two numbers $$$N$$$ and $$$M$$$, a 2D array $$$A$$$ of size $$$N$$$ * $$$M$$$ which contains 'x' or '.' only and two numbers $$$X$$$, $$$Y$$$ which donates a cell position in $$$A$$$ such that $$$X$$$ is the row number and $$$Y$$$ is the column number.</p><p>Determine whether all neighbors of the given cell are 'x' or not.</p><p><span class="tex-font-style-bf">Note:</span> The neighbor cell is any cell that shares an <span class="tex-font-style-bf">edge</span> or a <span class="tex-font-style-bf">corner</span> and it should be <span class="tex-font-style-bf">inside</span> 2D array.</p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/84c6dfb0d33a18bb2897464f6dc5d3968484a66c.png" style="max-width: 100.0%;max-height: 100.0%;"> </center> </div>

<h3>Input</h3>
<div class="section-title">Input</div><p>First line contains two numbers $$$N$$$, $$$M$$$ $$$(2 \le N,M \le 100)$$$ $$$N$$$ donates number of rows and $$$M$$$ donates number of columns.</p><p>Each of the next $$$N$$$ lines will contain $$$M$$$ symbol can be ('.' or 'x').</p><p>Last line contains two numbers $$$X$$$, $$$Y$$$ $$$(1 \le X \le N, 1 \le Y \le M)$$$.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print "<span class="tex-font-style-bf">yes</span>" if all neighbors of the given cell are 'x' otherwise, print "<span class="tex-font-style-bf">no</span>" without quotations.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
3 3
xxx
x.x
xxx
2 2

<strong>Output:</strong>
yes

</pre>

