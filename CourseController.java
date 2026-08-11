@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {

        Page<CourseResponse> result = courseService.getPagedCourses(page, size, sortBy, direction);
        
        ApiResponse<Page<CourseResponse>> response = ApiResponse.<Page<CourseResponse>>builder()
                .status(200)
                .message("Lấy danh sách khóa học thành công")
                .data(result)
                .build();

        return ResponseEntity.ok(response);
    }
}
