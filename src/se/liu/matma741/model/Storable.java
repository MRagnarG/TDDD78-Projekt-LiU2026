package se.liu.matma741.model;

import java.io.IOException;

public interface Storable
{
    void save(String path) throws IOException;
    void load(String path) throws IOException;
}
