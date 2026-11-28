// Description: Java 17 implJustProtementation of a GelSpread buffer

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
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

public class GiKbProtBuffGelSpread
	extends GiKbProtBuffGelInstruction
	implements IGiKbGelSpread
{
	protected String requiredIteratorName;
	protected String optionalExpandBetween;
	protected String optionalExpandBefore;
	protected String optionalExpandFirst;
	protected String requiredExpandEach;
	protected String optionalExpandLast;
	protected String optionalExpandLone;
	protected String optionalExpandEmpty;
	protected String optionalExpandAfter;

	public GiKbProtBuffGelSpread() {
		super();
		requiredIteratorName = IGiKbPubGelSpread.ITERATORNAME_INIT_VALUE;
		optionalExpandBetween = null;
		optionalExpandBefore = null;
		optionalExpandFirst = null;
		requiredExpandEach = IGiKbPubGelSpread.EXPANDEACH_INIT_VALUE;
		optionalExpandLast = null;
		optionalExpandLone = null;
		optionalExpandEmpty = null;
		optionalExpandAfter = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbProtGelSpread.CLASS_CODE );
	}

	@Override
	public String getRequiredIteratorName() {
		return(requiredIteratorName);
	}

	public void setRequiredIteratorName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredIteratorName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredIteratorName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredIteratorName = value;
	}

	@Override
	public String getOptionalExpandBetween() {
		return(optionalExpandBetween);
	}

	public void setOptionalExpandBetween( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandBetween",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandBetween = value;
	}

	@Override
	public String getOptionalExpandBefore() {
		return(optionalExpandBefore);
	}

	public void setOptionalExpandBefore( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandBefore",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandBefore = value;
	}

	@Override
	public String getOptionalExpandFirst() {
		return(optionalExpandFirst);
	}

	public void setOptionalExpandFirst( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandFirst",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandFirst = value;
	}

	@Override
	public String getRequiredExpandEach() {
		return(requiredExpandEach);
	}

	public void setRequiredExpandEach( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredExpandEach",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredExpandEach",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredExpandEach = value;
	}

	@Override
	public String getOptionalExpandLast() {
		return(optionalExpandLast);
	}

	public void setOptionalExpandLast( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandLast",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandLast = value;
	}

	@Override
	public String getOptionalExpandLone() {
		return(optionalExpandLone);
	}

	public void setOptionalExpandLone( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandLone",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandLone = value;
	}

	@Override
	public String getOptionalExpandEmpty() {
		return(optionalExpandEmpty);
	}

	public void setOptionalExpandEmpty( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandEmpty",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandEmpty = value;
	}

	@Override
	public String getOptionalExpandAfter() {
		return(optionalExpandAfter);
	}

	public void setOptionalExpandAfter( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandAfter",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandAfter = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbProtGelSpread rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey ) {
			IGiKbProtGelInstructionHPKey rhs = (IGiKbProtGelInstructionHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBetweenIdxKey rhs ) {
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBeforeIdxKey rhs ) {
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByFirstIdxKey rhs ) {
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEachIdxKey rhs ) {
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLastIdxKey rhs ) {
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLoneIdxKey rhs ) {
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEmptyIdxKey rhs ) {
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelSpread rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelSpreadH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBetweenIdxKey rhs ) {
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBeforeIdxKey rhs ) {
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByFirstIdxKey rhs ) {
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEachIdxKey rhs ) {
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLastIdxKey rhs ) {
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLoneIdxKey rhs ) {
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEmptyIdxKey rhs ) {
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getRequiredIteratorName() != null ) {
			hashCode = hashCode + getRequiredIteratorName().hashCode();
		}
		if( getOptionalExpandBetween() != null ) {
			hashCode = hashCode + getOptionalExpandBetween().hashCode();
		}
		if( getOptionalExpandBefore() != null ) {
			hashCode = hashCode + getOptionalExpandBefore().hashCode();
		}
		if( getOptionalExpandFirst() != null ) {
			hashCode = hashCode + getOptionalExpandFirst().hashCode();
		}
		if( getRequiredExpandEach() != null ) {
			hashCode = hashCode + getRequiredExpandEach().hashCode();
		}
		if( getOptionalExpandLast() != null ) {
			hashCode = hashCode + getOptionalExpandLast().hashCode();
		}
		if( getOptionalExpandLone() != null ) {
			hashCode = hashCode + getOptionalExpandLone().hashCode();
		}
		if( getOptionalExpandEmpty() != null ) {
			hashCode = hashCode + getOptionalExpandEmpty().hashCode();
		}
		if( getOptionalExpandAfter() != null ) {
			hashCode = hashCode + getOptionalExpandAfter().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbProtGelSpread rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBetweenIdxKey rhs ) {
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByBeforeIdxKey rhs ) {
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByFirstIdxKey rhs ) {
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEachIdxKey rhs ) {
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLastIdxKey rhs ) {
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByLoneIdxKey rhs ) {
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSpreadByEmptyIdxKey rhs ) {
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpread rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByBetweenIdxKey rhs ) {
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByBeforeIdxKey rhs ) {
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByFirstIdxKey rhs ) {
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByEachIdxKey rhs ) {
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByLastIdxKey rhs ) {
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByLoneIdxKey rhs ) {
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSpreadByEmptyIdxKey rhs ) {
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else {
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelSpread ) {
			setJustProtGelSpread( (GiKbProtBuffGelSpread)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelSpread" );
		}
	}

	@Override
	public void setGelSpread( IGiKbProtGelSpread src ) {
		super.setGelInstruction( src );
		setJustProtRequiredIteratorName(src.getRequiredIteratorName());
		setJustProtOptionalExpandBetween(src.getOptionalExpandBetween());
		setJustProtOptionalExpandBefore(src.getOptionalExpandBefore());
		setJustProtOptionalExpandFirst(src.getOptionalExpandFirst());
		setJustProtRequiredExpandEach(src.getRequiredExpandEach());
		setJustProtOptionalExpandLast(src.getOptionalExpandLast());
		setJustProtOptionalExpandLone(src.getOptionalExpandLone());
		setJustProtOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setJustProtOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbPubGelSpreadH ) {
			setGelSpread( (IGiKbPubGelSpreadH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelSpreadH" );
		}
	}

	@Override
	public void setGelSpread( IGiKbProtGelSpreadH src ) {
		super.setGelInstruction( src );
		setJustProtRequiredIteratorName(src.getRequiredIteratorName());
		setJustProtOptionalExpandBetween(src.getOptionalExpandBetween());
		setJustProtOptionalExpandBefore(src.getOptionalExpandBefore());
		setJustProtOptionalExpandFirst(src.getOptionalExpandFirst());
		setJustProtRequiredExpandEach(src.getRequiredExpandEach());
		setJustProtOptionalExpandLast(src.getOptionalExpandLast());
		setJustProtOptionalExpandLone(src.getOptionalExpandLone());
		setJustProtOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setJustProtOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubProtBuffGelSpread ) {
			setJustProtGelSpread( (GiKbPubProtBuffGelSpread)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubProtBuffGelSpread" );
		}
	}

	@Override
	public void setGelSpread( IGiKbPubGelSpread src ) {
		super.setGelInstruction( src );
		setJustProtRequiredIteratorName(src.getRequiredIteratorName());
		setJustProtOptionalExpandBetween(src.getOptionalExpandBetween());
		setJustProtOptionalExpandBefore(src.getOptionalExpandBefore());
		setJustProtOptionalExpandFirst(src.getOptionalExpandFirst());
		setJustProtRequiredExpandEach(src.getRequiredExpandEach());
		setJustProtOptionalExpandLast(src.getOptionalExpandLast());
		setJustProtOptionalExpandLone(src.getOptionalExpandLone());
		setJustProtOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setJustProtOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelSpreadH ) {
			setGelSpread( (IGiKbPubGelSpreadH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelSpreadH" );
		}
	}

	@Override
	public void setGelSpread( IGiKbPubGelSpreadH src ) {
		super.setGelInstruction( src );
		setJustProtRequiredIteratorName(src.getRequiredIteratorName());
		setJustProtOptionalExpandBetween(src.getOptionalExpandBetween());
		setJustProtOptionalExpandBefore(src.getOptionalExpandBefore());
		setJustProtOptionalExpandFirst(src.getOptionalExpandFirst());
		setJustProtRequiredExpandEach(src.getRequiredExpandEach());
		setJustProtOptionalExpandLast(src.getOptionalExpandLast());
		setJustProtOptionalExpandLone(src.getOptionalExpandLone());
		setJustProtOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setJustProtOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment()  + "\"" + Long.toString( getRequiredTenantId() ) + "\"" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\"" + "\"" + Long.toString( getRequiredGelInstId() ) + "\"" + "\"" + StringEscapeUtils.escapeXml11( getRequiredIteratorName() ) + "\"" + ( ( getOptionalExpandBetween() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandBetween() ) + "\"" ) + ( ( getOptionalExpandBefore() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandBefore() ) + "\"" ) + ( ( getOptionalExpandFirst() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandFirst() ) + "\"" ) + "\"" + StringEscapeUtils.escapeXml11( getRequiredExpandEach() ) + "\"" + ( ( getOptionalExpandLast() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandLast() ) + "\"" ) + ( ( getOptionalExpandLone() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandLone() ) + "\"" ) + ( ( getOptionalExpandEmpty() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandEmpty() ) + "\"" ) + ( ( getOptionalExpandAfter() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandAfter() ) + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbProtBuffGelSpread" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
