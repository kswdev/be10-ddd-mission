package com.back.search.domain;

import org.springframework.data.annotation.Id;
import lombok.Getter;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

import java.text.Normalizer;

import static java.text.Normalizer.Form.NFD;

@Getter
@Document(indexName = "posts")
@Setting(settingPath = "elasticsearch/posts-settings.json")
public class SearchPost {

    @Id
    private String id;

    @Field(type = FieldType.Text,
            analyzer = "korean_index_analyzer",
            searchAnalyzer = "korean_search_analyzer")
    private String title;

    @Field(type = FieldType.Text,
            analyzer = "standard")
    private String normalizedTitle;

    @Field(type = FieldType.Keyword)
    private String authorName;

    public SearchPost(String id, String title, String authorName) {
        this.id = id;
        this.authorName = authorName;
        this.title = title;
        this.normalizedTitle = Normalizer.normalize(title, NFD);
    }
}
