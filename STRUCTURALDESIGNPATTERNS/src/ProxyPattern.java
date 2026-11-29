/*

Proxy pattern is a structural design pattern that provides a surrogate/placeholder object for another object and
control access to the real object.

Key idea:
        Instead of the client interacting directly with the real object, it interacts with a proxy, which acts on behalf
        of the real object.
        The proxy and real object implement the same interface, so the client doesn't need to know whether it is talking
        to the proxy or the real object

 */

import java.util.HashMap;
import java.util.Map;

//Subject
interface VideoDownloader{
    String downloadVideo(String videoUrl);
}

//Real Subject
class RealVideoDownloader implements VideoDownloader{
    @Override
    public String downloadVideo(String videoUrl) {
        System.out.println("Downloading video from the url: " + videoUrl);
        return "Video content from" + videoUrl;
    }
}

//Proxy
class CachedVideoDownloader implements VideoDownloader{
    private RealVideoDownloader realVideoDownloader;
    private Map<String, String> cache;
    public CachedVideoDownloader(){
        this.realVideoDownloader = new RealVideoDownloader();
        this.cache = new HashMap<>();
    }

    @Override
    public String downloadVideo(String videoUrl) {
        //cache hit
        if(cache.containsKey(videoUrl)){
            System.out.println("Returning cached video for: " + videoUrl);
            return cache.get(videoUrl);
        }

        //cache miss
        System.out.println("Cache miss downloading ");
        String video = realVideoDownloader.downloadVideo(videoUrl);

        //Store download vide in cache
        cache.put(videoUrl, video);
        return video;
    }
}

//Main
public class ProxyPattern {
    static void main(String[] args) {
        VideoDownloader videoDownloader = new CachedVideoDownloader();

        //First request -> cache miss -> Real downloader
        videoDownloader.downloadVideo("pattern_url");

        //second request -> cache hit ->
        videoDownloader.downloadVideo("pattern_url");
    }
}

/*
Behind the scene:
First Request: Client -> CachedVideoDownloader -> Cache doesn't contain URL -> RealVideoDownloader -> Download video -> Store result in cache
Second Request: Client -> CachedVideoDownloader -> Cache contains URL -> Return cached video
The expensive RealVideoDownloader is therefore not called again



When to use:
- When to object creation is expensive, and you want to delay the operation.
- When you want to control access to sensitive operations or add permissions.
- When interesting with remote objects.
- When you need lazy loading in your system.
 */