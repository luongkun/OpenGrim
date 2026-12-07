__int64 *__fastcall sub_46EF35C420F0(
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
        void *a27,
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)())
{
  __int64 *result; // rax
  __int64 v31; // rdx
  __int64 v32; // rsi
  void *v33; // [rsp+128h] [rbp+20h] BYREF

  result = a2;
  v31 = *a3;
  if ( *a3 != 0 )
  {
    v32 = *result;
    if ( *result != 0 )
    {
      v33 = &unk_46EF43E2E589;
      a5 = &unk_46EF43E3B822;
      a6 = sub_46EF37FCCCD0;
      a7 = &unk_46EF43E2E56A;
      a8 = &unk_46EF43E3B831;
      a9 = sub_46EF37FCD000;
      a10 = &unk_46EF43E2E1FF;
      a11 = &unk_46EF43E3B83B;
      a12 = sub_46EF37FCCBB0;
      a13 = &unk_46EF43E2EDEE;
      a14 = &unk_46EF43E3B845;
      a15 = sub_46EF37FCD120;
      a16 = &unk_46EF43E2E999;
      a17 = &unk_46EF43E3B845;
      a18 = sub_46EF37FCD220;
      a19 = &unk_46EF43E2E6CD;
      a20 = &unk_46EF43E3B845;
      a21 = sub_46EF37FCD320;
      a22 = &unk_46EF43E2EDE8;
      a23 = &unk_46EF43E3B84F;
      a24 = sub_46EF37FCD420;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E229;
      a27 = &unk_46EF37FCD500;
      a28 = &unk_46EF43E3B860;
      a29 = &unk_46EF43E2E23E;
      a30 = sub_46EF37FCD510;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v32 + 1720LL))(
                            v32,
                            v31,
                            &v33,
                            9);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 1824LL))(v32);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 128LL))(v32);
      }
    }
  }
  return result;
}
