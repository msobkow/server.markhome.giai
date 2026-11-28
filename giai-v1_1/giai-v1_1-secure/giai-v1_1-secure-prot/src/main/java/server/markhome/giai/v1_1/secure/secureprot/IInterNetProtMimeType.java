// Description: Java 25 protected interface for a MimeType record implementation

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secureprot;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

/**
 *	IInterNetProtMimeType persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IInterNetProtMimeType
{
	public static final int MIMETYPEID_MIN_VALUE = 0;
	public static final String S_INIT_CREATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_CREATED_BY = CFDbKeyHash256.fromHex(S_INIT_CREATED_BY);
	public static final String S_INIT_UPDATED_BY = "0000000000000000000000000000000000000000000000000000000000000000";
	public static final CFDbKeyHash256 INIT_UPDATED_BY = CFDbKeyHash256.fromHex(S_INIT_UPDATED_BY);
	public static final int MIMETYPEID_INIT_VALUE = 0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public static final String FILETYPES_INIT_VALUE = new String( "" );
	public final static int CLASS_CODE = 0xa103;
	public final static String S_CLASS_CODE = "a103";

	public int getClassCode();

	public CFDbKeyHash256 getCreatedByUserId();

	public void setCreatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getCreatedAt();

	public void setCreatedAt( LocalDateTime value );

	public CFDbKeyHash256 getUpdatedByUserId();

	public void setUpdatedByUserId( CFDbKeyHash256 value );

	public LocalDateTime getUpdatedAt();

	public void setUpdatedAt( LocalDateTime value );

	public Integer getPKey();
	public void setPKey(Integer requiredMimeTypeId);
	public int getRequiredMimeTypeId();
	public void setRequiredMimeTypeId( int value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalFileTypes();
	public void setOptionalFileTypes( String value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IInterNetProtMimeType src );

	public void setMimeType( IInterNetProtMimeType src );

	public void set( IInterNetProtMimeTypeH src );

	public void setMimeType( IInterNetProtMimeTypeH src );

	public void set( IInterNetPubMimeType src );

	public void setMimeType( IInterNetPubMimeType src );

	public void set( IInterNetPubMimeTypeH src );

	public void setMimeType( IInterNetPubMimeTypeH src );

	public String getXmlAttrFragment();

	public String toString();
}
