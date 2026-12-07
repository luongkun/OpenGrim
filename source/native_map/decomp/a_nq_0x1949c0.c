__int64 *__fastcall sub_46EF35C849C0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)())
{
  __int64 *result; // rax
  __int64 v43; // rdx
  __int64 v44; // rsi
  void *v45; // [rsp+188h] [rbp+20h] BYREF

  result = a2;
  v43 = *a3;
  if ( *a3 != 0 )
  {
    v44 = *result;
    if ( *result != 0 )
    {
      v45 = &unk_46EF43E2E227;
      a5 = &unk_46EF43E2E238;
      a6 = sub_46EF3D438430;
      a7 = &unk_46EF43E2E227;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF3D439480;
      a10 = &unk_46EF43E2E242;
      a11 = &unk_46EF43E2E250;
      a12 = sub_46EF3D43A540;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2E270;
      a15 = sub_46EF3D43AD20;
      a16 = &unk_46EF43E2E242;
      a17 = &unk_46EF43E2E270;
      a18 = sub_46EF3D43B1A0;
      a19 = &unk_46EF43E2E2C0;
      a20 = &unk_46EF43E2E2D0;
      a21 = sub_46EF3D43B580;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E2F0;
      a24 = sub_46EF3D43D590;
      a25 = &unk_46EF43E2E242;
      a26 = &unk_46EF43E2E2F0;
      a27 = sub_46EF3D43DD10;
      a28 = &unk_46EF43E2E354;
      a29 = &unk_46EF43E2E360;
      a30 = sub_46EF3D43E170;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E380;
      a33 = sub_46EF3D441690;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E420;
      a36 = sub_46EF3D4434D0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E4C0;
      a39 = sub_46EF3D443B80;
      a40 = &unk_46EF43E43E10;
      a41 = &unk_46EF43E2E23E;
      a42 = sub_46EF3D444D60;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v44 + 1720LL))(
                            v44,
                            v43,
                            &v45,
                            13);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v44 + 1824LL))(v44);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v44 + 128LL))(v44);
      }
    }
  }
  return result;
}
