<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/L">L. String Functions</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given two numbers $$$N$$$, $$$Q$$$ and a string $$$S$$$ of size $$$N$$$. Followed by Q lines of the following queries: </p><ul> <li> <span class="tex-font-style-bf">pop_back</span> : remove the last character in the string. </li><li> <span class="tex-font-style-bf">front</span> : print the first character in the string. </li><li> <span class="tex-font-style-bf">back</span> : print the last character in the string. </li><li> <span class="tex-font-style-bf">sort l r</span> : where $$$(1 \le l,r \le |S|)$$$ sort all characters of $$$S$$$ from $$$l$$$ to $$$r$$$. </li><li> <span class="tex-font-style-bf">reverse l r </span>: where $$$(1 \le l,r \le |S|)$$$ reverse all characters of $$$S$$$ from $$$l$$$ to $$$r$$$. </li><li> <span class="tex-font-style-bf">print pos </span>: where $$$(1 \le pos \le |S|)$$$ print the character in the index $$$pos$$$. </li><li> <span class="tex-font-style-bf">substr l r </span>: where $$$(1 \le l,r \le |S|)$$$ print sub-string of $$$s$$$ from $$$l$$$ to $$$r$$$. </li><li> <span class="tex-font-style-bf">push_back x </span>: add character $$$x$$$ in the end of the string. </li></ul><p>For each query, print the answer associated with it in a single line. </p><p><span class="tex-font-style-bf">It's guaranteed that in the first 7 types of the query, the string is not empty</span>.</p><p><span class="tex-font-style-bf">it's recommended to use built-in functions of String</span>.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>The first line contains two integers $$$N$$$, $$$Q$$$ $$$(1 \le N, Q \le 10^3)$$$ $$$N$$$ denoting the size of the string and Q number of queries.</p><p>The second line contains the string $$$S$$$ consists of only <span class="tex-font-style-bf">lowercase</span> English letters.</p><p>Next $$$Q$$$ lines contain the queries.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>For each query, print the answer associated with it in a single line. </p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
18 8
assiutinupperegypt
substr 1 6
sort 5 8
pop_back
back
reverse 1 6
front
push_back i
print 4

<strong>Output:</strong>
assiut
p
n
s

</pre>

