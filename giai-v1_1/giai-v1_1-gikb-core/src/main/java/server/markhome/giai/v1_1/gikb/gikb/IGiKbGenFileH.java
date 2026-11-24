// Description: Java 25 interface for a GenFile history object

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbGenFileH provides access to history records matching the GiKbGenFile object change history.
 */
public interface IGiKbGenFileH extends IGiKbGenRuleH
{
	public String getOptionalGenerateOnce();
	public void setOptionalGenerateOnce( String value );
	public String getOptionalSourceBundle();
	public void setOptionalSourceBundle( String value );
	public Long getOptionalSourceBundleTenantId();
	public void setOptionalSourceBundleTenantId( Long value );
	public Long getOptionalSourceBundleGelCacheId();
	public void setOptionalSourceBundleGelCacheId( Long value );
	public Long getOptionalSourceBundleGelId();
	public void setOptionalSourceBundleGelId( Long value );
	public String getOptionalModuleName();
	public void setOptionalModuleName( String value );
	public Long getOptionalModuleNameTenantId();
	public void setOptionalModuleNameTenantId( Long value );
	public Long getOptionalModuleNameGelCacheId();
	public void setOptionalModuleNameGelCacheId( Long value );
	public Long getOptionalModuleNameGelId();
	public void setOptionalModuleNameGelId( Long value );
	public String getOptionalBasePackageName();
	public void setOptionalBasePackageName( String value );
	public Long getOptionalBasePackageTenantId();
	public void setOptionalBasePackageTenantId( Long value );
	public Long getOptionalBasePackageGelCacheId();
	public void setOptionalBasePackageGelCacheId( Long value );
	public Long getOptionalBasePackageGelId();
	public void setOptionalBasePackageGelId( Long value );
	public String getOptionalSubPackageName();
	public void setOptionalSubPackageName( String value );
	public Long getOptionalSubPackageTenantId();
	public void setOptionalSubPackageTenantId( Long value );
	public Long getOptionalSubPackageGelCacheId();
	public void setOptionalSubPackageGelCacheId( Long value );
	public Long getOptionalSubPackageGelId();
	public void setOptionalSubPackageGelId( Long value );
	public String getOptionalExpansionClassName();
	public void setOptionalExpansionClassName( String value );
	public Long getOptionalExpansionClassNameTenantId();
	public void setOptionalExpansionClassNameTenantId( Long value );
	public Long getOptionalExpansionClassNameGelCacheId();
	public void setOptionalExpansionClassNameGelCacheId( Long value );
	public Long getOptionalExpansionClassNameGelId();
	public void setOptionalExpansionClassNameGelId( Long value );
	public String getOptionalExpansionKeyName();
	public void setOptionalExpansionKeyName( String value );
	public Long getOptionalExpansionKeyNameTenantId();
	public void setOptionalExpansionKeyNameTenantId( Long value );
	public Long getOptionalExpansionKeyNameGelCacheId();
	public void setOptionalExpansionKeyNameGelCacheId( Long value );
	public Long getOptionalExpansionKeyNameGelId();
	public void setOptionalExpansionKeyNameGelId( Long value );
	public String getOptionalExpansionFileName();
	public void setOptionalExpansionFileName( String value );
	public Long getOptionalExpansionFileNameTenantId();
	public void setOptionalExpansionFileNameTenantId( Long value );
	public Long getOptionalExpansionFileNameGelCacheId();
	public void setOptionalExpansionFileNameGelCacheId( Long value );
	public Long getOptionalExpansionFileNameGelId();
	public void setOptionalExpansionFileNameGelId( Long value );
	@Override
	public boolean equals( Object obj );

	@Override
	public int hashCode();

	//@Override
	public int compareTo( Object obj );

	public void setGenFile( IGiKbGenFile src );
	public void setGenFile( IGiKbGenFileH src );}
