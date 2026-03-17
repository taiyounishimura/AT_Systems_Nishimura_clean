package com.example.automatictransmissionpartsinventory.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

<<<<<<< HEAD
=======
import jakarta.validation.Valid;

>>>>>>> origin/main
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
<<<<<<< HEAD
import org.springframework.util.StringUtils;

import com.example.automatictransmissionpartsinventory.dto.AdvancedSearchCriteria;
import com.example.automatictransmissionpartsinventory.entity.AutomativePart;
import com.example.automatictransmissionpartsinventory.entity.Category;
import com.example.automatictransmissionpartsinventory.exception.ServiceException;
import com.example.automatictransmissionpartsinventory.repository.CategoryRepository;
import com.example.automatictransmissionpartsinventory.service.AutomaticPartService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

=======

import com.example.automatictransmissionpartsinventory.dto.AdvancedSearchCriteria;
import com.example.automatictransmissionpartsinventory.entity.AutomativePart;
import com.example.automatictransmissionpartsinventory.exception.ServiceException;
import com.example.automatictransmissionpartsinventory.service.AutomaticPartService;

import lombok.extern.slf4j.Slf4j;
/**
 * AT部品在庫管理システム - Controller層
 * 
 * Phase 6で実装するWeb制御機能
 * - HTTPリクエスト・レスポンス処理
 * - Service層との連携
 * - View層へのデータ受け渡し
 * - エラーハンドリング
 * 
 * @author Phase 6開発者
 * @version 1.0
 */
>>>>>>> origin/main
@Controller
@RequestMapping("/parts")
@Slf4j
public class AutomaticPartController {
<<<<<<< HEAD
    
    @Autowired
    private AutomaticPartService automaticPartService;

    @Autowired
    private CategoryRepository categoryRepository;
=======
	
    @Autowired
    private AutomaticPartService automaticPartService;
    
>>>>>>> origin/main

    // ========================================
    // 1. 一覧表示機能
    // ========================================
<<<<<<< HEAD
   @GetMapping
public String list(Model model) {
    log.info("部品一覧表示処理開始");
    try {
        List<AutomativePart> parts = automaticPartService.findAllParts();
        List<Category> categories = categoryRepository.findAll();
        model.addAttribute("parts", parts);
        model.addAttribute("categories", categories);    
        log.info("部品一覧表示処理完了: {} 件取得", parts.size());
        return "parts/list";
    } catch (Exception e) {
        log.error("部品一覧表示エラー", e);
        model.addAttribute("errorMessage", "データ取得に失敗しました");
        return "error";
    }
}
=======
    
    /**
     * 部品一覧表示
     * URL: GET /parts
     */
    @GetMapping
    public String list(Model model) {
        log.info("部品一覧表示処理開始");
        
        try {
            List<AutomativePart> parts = automaticPartService.findAllParts();
            model.addAttribute("parts", parts);
            
            
            log.info("部品一覧表示処理完了: {} 件取得", parts.size());
            return "parts/list";
            
        } catch (Exception e) {
            log.error("部品一覧表示エラー", e);
            model.addAttribute("errorMessage", "データ取得に失敗しました");
            return "error";
        }
    }
>>>>>>> origin/main

    // ========================================
    // 2. 詳細表示機能
    // ========================================
<<<<<<< HEAD
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        log.info("部品詳細表示処理開始: ID={}", id);
        try {
            Optional<AutomativePart> partOptional = automaticPartService.findById(id);
=======
    
    /**
     * 部品詳細表示
     * URL: GET /parts/{id}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        log.info("部品詳細表示処理開始: ID={}", id);
        
        try {
            Optional<AutomativePart> partOptional = automaticPartService.findById(id);
            
>>>>>>> origin/main
            if (partOptional.isPresent()) {
                model.addAttribute("part", partOptional.get());
                log.info("部品詳細表示処理完了: ID={}", id);
                return "parts/detail";
            } else {
                log.warn("部品が見つかりません: ID={}", id);
                model.addAttribute("errorMessage", "指定された部品が見つかりません");
                return "error";
            }
<<<<<<< HEAD
=======
            
>>>>>>> origin/main
        } catch (Exception e) {
            log.error("部品詳細表示エラー: ID={}", id, e);
            model.addAttribute("errorMessage", "データ取得に失敗しました");
            return "error";
        }
    }

    // ========================================
    // 3. 新規登録画面表示
    // ========================================
<<<<<<< HEAD
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("新規登録画面表示処理開始");
        model.addAttribute("part", new AutomativePart());
        model.addAttribute("categories", categoryRepository.findAll());
=======
    
    /**
     * 新規登録画面表示
     * URL: GET /parts/new
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("新規登録画面表示処理開始");
        
        // 空のAutomaticPartオブジェクトを作成してフォームに渡す
        model.addAttribute("part", new AutomativePart());
        
        
>>>>>>> origin/main
        log.info("新規登録画面表示処理完了");
        return "parts/form";
    }

    // ========================================
    // 4. 新規登録処理
    // ========================================
<<<<<<< HEAD
    @PostMapping
    public String create(@Valid AutomativePart part, BindingResult result, Model model) {
        log.info("新規登録処理開始: {}", part.getPartName());
        try {
            if (result.hasErrors()) {
                log.warn("バリデーションエラー: {}", result.getAllErrors());
                model.addAttribute("categories", categoryRepository.findAll());
                return "parts/form";
            }

            // カテゴリ反映
            if (part.getCategory() != null && part.getCategory().getId() != null) {
                categoryRepository.findById(part.getCategory().getId())
                                  .ifPresent(part::setCategory);
            } else {
                part.setCategory(null);
            }

            // 部品番号重複チェック
            if (automaticPartService.isPartNumberDuplicated(part.getPartNumber(), null)) {
                log.warn("部品番号重複: {}", part.getPartNumber());
                result.rejectValue("partNumber", "duplicate.part.partNumber", "この部品番号は既に使用されています");
                model.addAttribute("categories", categoryRepository.findAll());
                return "parts/form";
            }

            automaticPartService.registerPart(part);
            return "redirect:/parts";

        } catch (ServiceException e) {
            log.error("新規登録処理エラー（ServiceException）: {}", part.getPartName(), e);
            model.addAttribute("errorMessage", "登録処理に失敗しました: " + e.getMessage());
            model.addAttribute("categories", categoryRepository.findAll());
            return "parts/form";
        } catch (Exception e) {
            log.error("新規登録処理エラー（予期せぬ例外）: {}", part.getPartName(), e);
            model.addAttribute("errorMessage", "システムエラーが発生しました");
            model.addAttribute("categories", categoryRepository.findAll());
=======
    
    /**
     * 新規登録処理
     * URL: POST /parts
     */
    @PostMapping
    public String create(@Valid AutomativePart part, BindingResult result, Model model) {
        log.info("新規登録処理開始: {}", part.getPartName());
        
        try {
            // バリデーションエラーチェック
            if (result.hasErrors()) {
                log.warn("バリデーションエラー: {}", result.getAllErrors());
                return "parts/form";
            }
            
            // 部品番号の重複チェック
            if (automaticPartService.isPartNumberDuplicated(part.getPartNumber(), null)) {
                log.warn("部品番号重複: {}", part.getPartNumber());
                result.rejectValue("partNumber", "duplicate.part.partNumber", "この部品番号は既に使用されています");
                return "parts/form";
            }
            
            // 新規登録実行
            AutomativePart savedPart = automaticPartService.registerPart(part);
            
            log.info("新規登録処理完了: ID={}, 部品番号={}", savedPart.getId(), savedPart.getPartNumber());
            
            // PRGパターン：POST-Redirect-Get
            return "redirect:/parts";
            
        } catch (ServiceException e) {
            log.error("新規登録処理エラー（ServiceException）: {}", part.getPartName(), e);
            model.addAttribute("errorMessage", "登録処理に失敗しました: " + e.getMessage());
            return "parts/form";
            
        } catch (Exception e) {
            log.error("新規登録処理エラー（予期せぬ例外）: {}", part.getPartName(), e);
            model.addAttribute("errorMessage", "システムエラーが発生しました");
>>>>>>> origin/main
            return "parts/form";
        }
    }

    // ========================================
    // 5. 編集画面表示
    // ========================================
<<<<<<< HEAD
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        log.info("編集画面表示処理開始: ID={}", id);
        try {
            Optional<AutomativePart> partOptional = automaticPartService.findById(id);
            if (partOptional.isPresent()) {
                model.addAttribute("part", partOptional.get());
                model.addAttribute("isEdit", true);
                model.addAttribute("categories", categoryRepository.findAll());
=======
    
    /**
     * 編集画面表示
     * URL: GET /parts/{id}/edit
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        log.info("編集画面表示処理開始: ID={}", id);
        
        try {
            Optional<AutomativePart> partOptional = automaticPartService.findById(id);
            
            if (partOptional.isPresent()) {
                model.addAttribute("part", partOptional.get());
                model.addAttribute("isEdit", true); // 編集モードのフラグ
                
>>>>>>> origin/main
                log.info("編集画面表示処理完了: ID={}", id);
                return "parts/form";
            } else {
                log.warn("編集対象部品が見つかりません: ID={}", id);
                model.addAttribute("errorMessage", "指定された部品が見つかりません");
                return "error";
            }
<<<<<<< HEAD
=======
            
>>>>>>> origin/main
        } catch (Exception e) {
            log.error("編集画面表示エラー: ID={}", id, e);
            model.addAttribute("errorMessage", "データ取得に失敗しました");
            return "error";
        }
    }

    // ========================================
    // 6. 更新処理
    // ========================================
<<<<<<< HEAD
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid AutomativePart part, 
                         BindingResult result, Model model) {
        log.info("更新処理開始: ID={}, 部品名={}", id, part.getPartName());
        try {
            if (result.hasErrors()) {
                log.warn("バリデーションエラー: {}", result.getAllErrors());
                model.addAttribute("isEdit", true);
                model.addAttribute("categories", categoryRepository.findAll());
                return "parts/form";
            }

=======
    
    /**
     * 更新処理
     * URL: POST /parts/{id}
     */
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid AutomativePart part, 
                        BindingResult result, Model model) {
        log.info("更新処理開始: ID={}, 部品名={}", id, part.getPartName());
        
        try {
            // バリデーションエラーチェック
            if (result.hasErrors()) {
                log.warn("バリデーションエラー: {}", result.getAllErrors());
                model.addAttribute("isEdit", true);
                return "parts/form";
            }
            
            // 部品番号の重複チェック（自身を除く）
>>>>>>> origin/main
            if (automaticPartService.isPartNumberDuplicated(part.getPartNumber(), id)) {
                log.warn("部品番号重複: {}", part.getPartNumber());
                result.rejectValue("partNumber", "duplicate.part.partNumber", "この部品番号は既に使用されています");
                model.addAttribute("isEdit", true);
<<<<<<< HEAD
                model.addAttribute("categories", categoryRepository.findAll());
                return "parts/form";
            }

            // カテゴリ反映
            if (part.getCategory() != null && part.getCategory().getId() != null) {
                categoryRepository.findById(part.getCategory().getId())
                                  .ifPresent(part::setCategory);
            } else {
                part.setCategory(null);
            }

            automaticPartService.updatePart(id, part);
            return "redirect:/parts";

=======
                return "parts/form";
            }
            
            // 更新処理実行
            AutomativePart updatedPart = automaticPartService.updatePart(id, part);
            
            log.info("更新処理完了: ID={}, 部品番号={}", updatedPart.getId(), updatedPart.getPartNumber());
            
            // PRGパターン：POST-Redirect-Get
            return "redirect:/parts";
            
>>>>>>> origin/main
        } catch (ServiceException e) {
            log.error("更新処理エラー（ServiceException）: ID={}", id, e);
            model.addAttribute("errorMessage", "更新処理に失敗しました: " + e.getMessage());
            model.addAttribute("isEdit", true);
<<<<<<< HEAD
            model.addAttribute("categories", categoryRepository.findAll());
            return "parts/form";
=======
            return "parts/form";
            
>>>>>>> origin/main
        } catch (Exception e) {
            log.error("更新処理エラー（予期せぬ例外）: ID={}", id, e);
            model.addAttribute("errorMessage", "システムエラーが発生しました");
            model.addAttribute("isEdit", true);
<<<<<<< HEAD
            model.addAttribute("categories", categoryRepository.findAll());
=======
>>>>>>> origin/main
            return "parts/form";
        }
    }

    // ========================================
    // 7. 削除処理
    // ========================================
<<<<<<< HEAD
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        log.info("削除処理開始: ID={}", id);
        try {
            automaticPartService.deletePart(id);
            log.info("削除処理完了: ID={}", id);
            return "redirect:/parts";
        } catch (ServiceException e) {
            log.error("削除処理エラー（ServiceException）: ID={}", id, e);
            return "redirect:/parts?error=delete";
=======
    
    /**
     * 削除処理
     * URL: POST /parts/{id}/delete
     */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        log.info("削除処理開始: ID={}", id);
        
        try {
            automaticPartService.deletePart(id);
            
            log.info("削除処理完了: ID={}", id);
            
            // PRGパターン：POST-Redirect-Get
            return "redirect:/parts";
            
        } catch (ServiceException e) {
            log.error("削除処理エラー（ServiceException）: ID={}", id, e);
            // 削除失敗時は一覧画面にリダイレクトしてエラーメッセージを表示
            // 実際の実装では、リダイレクト先でエラーメッセージを表示する仕組みが必要
            return "redirect:/parts?error=delete";
            
>>>>>>> origin/main
        } catch (Exception e) {
            log.error("削除処理エラー（予期せぬ例外）: ID={}", id, e);
            return "redirect:/parts?error=system";
        }
    }

    // ========================================
    // 8. 検索機能
    // ========================================
<<<<<<< HEAD
@GetMapping("/search")
public String search(@RequestParam(required = false) String partName,
                     @RequestParam(required = false) String manufacturer,
                     @RequestParam(required = false) BigDecimal minPrice,
                     @RequestParam(required = false) BigDecimal maxPrice,
                     @RequestParam(required = false) String categoryId,
                     Model model) {

    // 部品名とメーカーをtrimして空文字はnullに
    String partNameTrimmed = StringUtils.hasText(partName) ? partName.trim() : null;
    String manufacturerTrimmed = StringUtils.hasText(manufacturer) ? manufacturer.trim() : null;

    // カテゴリIDをLongに変換
    Long categoryIdParsed = null;
    if (categoryId != null && !categoryId.isEmpty()) {
        try {
            categoryIdParsed = Long.valueOf(categoryId);
        } catch (NumberFormatException e) {
            log.warn("不正なカテゴリID: {}", categoryId);
        }
    }

    // min/max価格はそのままnullを保持（変換不要）
    BigDecimal minPriceParsed = minPrice;
    BigDecimal maxPriceParsed = maxPrice;

    log.info("検索処理開始: 部品名={}, カテゴリ={}, メーカー={}, 最低価格={}, 最高価格={}", 
             partNameTrimmed, categoryIdParsed, manufacturerTrimmed, minPriceParsed, maxPriceParsed);

    try {
      List<AutomativePart> searchResults;
  boolean hasSearchCondition = partNameTrimmed != null || manufacturerTrimmed != null ||
                               categoryIdParsed != null || minPriceParsed != null || maxPriceParsed != null;
if (hasSearchCondition) {
    searchResults = automaticPartService.findByConditions(
    partNameTrimmed,
    manufacturerTrimmed,
    minPriceParsed,
    maxPriceParsed,
    categoryIdParsed
);
} else {
    searchResults = automaticPartService.findAllParts();
}

        List<Category> categories = categoryRepository.findAll();
        model.addAttribute("parts", searchResults);
        model.addAttribute("categories", categories); 
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("searchPartName", partName);
        model.addAttribute("searchManufacturer", manufacturer);
        model.addAttribute("searchMinPrice", minPrice);
        model.addAttribute("searchMaxPrice", maxPrice);

        return "parts/list";

    } catch (Exception e) {
        log.error("検索処理エラー", e);
        model.addAttribute("errorMessage", "検索処理に失敗しました");
        return "error";
    }
}

    @PostMapping("/reset-search")
    public String resetSearch(Model model) {
        log.info("検索条件リセット");
        return "redirect:/parts/advanced-search";
    }

    private Map<String, Object> createErrorResponse(String message, Object details) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        if (details != null) {
            response.put("details", details);
        }
        return response;
    }

    @GetMapping("/search-statistics")
    @ResponseBody
    public ResponseEntity<?> getSearchStatistics(AdvancedSearchCriteria criteria) {
        criteria.setPartName(StringUtils.hasText(criteria.getPartName()) ? criteria.getPartName().trim() : null);
criteria.setManufacturer(StringUtils.hasText(criteria.getManufacturer()) ? criteria.getManufacturer().trim() : null);
criteria.setCategoryName(StringUtils.hasText(criteria.getCategoryName()) ? criteria.getCategoryName().trim() : null);
        log.info("検索統計情報API呼び出し開始");
        try {
            Map<String, Object> statistics = automaticPartService.getSearchStatistics(criteria);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("statistics", statistics);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("検索統計情報取得でエラーが発生しました", e);
            return ResponseEntity.badRequest().body(createErrorResponse("統計情報の取得に失敗しました", e.getMessage()));
        }
    }
=======
    
    /**
     * 検索機能
     * URL: GET /parts/search
     */
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String partName,
                        @RequestParam(required = false) String manufacturer,
                        @RequestParam(required = false) BigDecimal minPrice,
                        @RequestParam(required = false) BigDecimal maxPrice,
                        Model model) {
        
        log.info("検索処理開始: 部品名={}, メーカー={}, 最低価格={}, 最高価格={}", 
                partName, manufacturer, minPrice, maxPrice);
        
        try {
            List<AutomativePart> searchResults;
            
            // パラメータがすべて空の場合は全件取得
            boolean hasSearchCondition = (partName != null && !partName.trim().isEmpty()) ||
                                        (manufacturer != null && !manufacturer.trim().isEmpty()) ||
                                        minPrice != null || maxPrice != null ;
            
            if (hasSearchCondition) {
                searchResults = automaticPartService.findByConditions(partName, manufacturer, minPrice, maxPrice);
                log.info("検索処理完了: {} 件取得", searchResults.size());
            } else {
                searchResults = automaticPartService.findAllParts();
                log.info("全件取得完了: {} 件取得", searchResults.size());
            }
            
            // 検索結果をモデルに追加
            model.addAttribute("parts", searchResults);
            
            // 検索条件を再表示のためにモデルに追加
            model.addAttribute("searchPartName", partName);
            model.addAttribute("searchManufacturer", manufacturer);
            model.addAttribute("searchMinPrice", minPrice);
            model.addAttribute("searchMaxPrice", maxPrice);
            
            
            return "parts/list";
            
        } catch (Exception e) {
            log.error("検索処理エラー", e);
            model.addAttribute("errorMessage", "検索処理に失敗しました");
            return "error";
        }
    }
 /**
  * 検索条件のリセット処理
  * POST /parts/reset-search
  */
 @PostMapping("/reset-search")
 public String resetSearch(Model model) {
     log.info("検索条件リセット");
     
     // 空の検索条件で高度検索画面にリダイレクト
     return "redirect:/parts/advanced-search";
 }

 /**
  * エラーレスポンス作成用の補助メソッド
  */
 private Map<String, Object> createErrorResponse(String message, Object details) {
     Map<String, Object> response = new HashMap<>();
     response.put("success", false);
     response.put("message", message);
     response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
     
     if (details != null) {
         response.put("details", details);
     }
     
     return response;
 }

 /**
  * 検索結果の統計情報表示
  * GET /parts/search-statistics
  */
 @GetMapping("/search-statistics")
 @ResponseBody
 public ResponseEntity<?> getSearchStatistics(AdvancedSearchCriteria criteria) {
     log.info("検索統計情報API呼び出し開始");
     
     try {
         Map<String, Object> statistics = automaticPartService.getSearchStatistics(criteria);
         
         Map<String, Object> response = new HashMap<>();
         response.put("success", true);
         response.put("statistics", statistics);
         
         return ResponseEntity.ok(response);
         
     } catch (Exception e) {
         log.error("検索統計情報取得でエラーが発生しました", e);
         return ResponseEntity.badRequest().body(createErrorResponse("統計情報の取得に失敗しました", e.getMessage()));
     }
 }
>>>>>>> origin/main
}