# R8 only removes unused code here; class and member names are left untouched so that
# crash stack traces stay readable without a mapping file.
-dontobfuscate

# The app has no reflection of its own: manifest components, views inflated from XML and
# enum valueOf() are already covered by the default Android rules.
