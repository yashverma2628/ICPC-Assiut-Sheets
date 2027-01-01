<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219856/problem/X">X. Comparison</a></h2>
<h3>Sheet #4 (Strings) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 4 seconds &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a string <span class="tex-span"><i>S</i></span>. Print the <span class="tex-font-style-bf">smallest</span> string that can be obtained by doing the following operations on the original string <span class="tex-font-style-bf">only</span>: </p><ul> <li> <span class="tex-font-style-bf">Split</span> the string into two <span class="tex-font-style-bf">non empty</span> consecutive strings (for example if you split the string into <span class="tex-span"><i>X</i></span> and <span class="tex-span"><i>Y</i></span> so <span class="tex-span"><i>S</i></span> = <span class="tex-span"><i>X</i> + <i>Y</i></span>). </li><li> <span class="tex-font-style-bf">Sort</span> every one of the separated strings. </li><li> <span class="tex-font-style-bf">Re-concatenate</span> the two stings into one string. </li></ul> <span class="tex-font-style-bf">Note:</span> If you couldn't split the string print the <span class="tex-font-style-bf">original</span> string.</div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line contains a string <span class="tex-span"><i>S</i></span> <span class="tex-span">(1 ≤ |<i>S</i>| ≤ 10<sup class="upper-index">4</sup>)</span> where |S| is the length of the string and it consists of <span class="tex-font-style-bf">lowercase</span> English letters.</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the smallest string that can be obtained.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
acmicpc
<strong>Output:</strong>
acccimp
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>All possible strings that can be obtained : </p><ul> <li> a + cmicpc : after sorting each part &gt; a + cccimp = acccimp<p> </p></li><li> ac + micpc : after sorting each part &gt; ac + ccimp = acccimp<p> </p></li><li> acm + icpc : after sorting each part &gt; acm + ccip = acmccip<p> </p></li><li> acmi + cpc : after sorting each part &gt; acim + ccp = acimccp<p> </p></li><li> acmic + pc : after sorting each part &gt; accim + cp = accimcp<p> </p></li><li> acmicp + c : after sorting each part &gt; accimp + c = accimpc</li></ul><p>So the smallest one is "acccimp" .</p>
